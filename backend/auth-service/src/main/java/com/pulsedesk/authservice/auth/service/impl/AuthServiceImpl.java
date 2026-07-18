package com.pulsedesk.authservice.auth.service.impl;

import com.pulsedesk.authservice.auth.dto.request.LoginRequest;
import com.pulsedesk.authservice.auth.dto.request.RegisterRequest;
import com.pulsedesk.authservice.auth.dto.response.AuthenticatedUserResponse;
import com.pulsedesk.authservice.auth.dto.response.LoginResponse;
import com.pulsedesk.authservice.auth.dto.response.RegisterResponse;
import com.pulsedesk.authservice.auth.entity.AccountStatus;
import com.pulsedesk.authservice.auth.entity.User;
import com.pulsedesk.authservice.auth.mapper.UserMapper;
import com.pulsedesk.authservice.auth.repository.UserRepository;
import com.pulsedesk.authservice.auth.service.AuthService;
import com.pulsedesk.authservice.common.exception.*;
import com.pulsedesk.authservice.common.helper.AuthUserDetails;
import com.pulsedesk.authservice.common.security.jwt.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        // check if email already exists
        if (userRepository.existsByEmail(request.email())) {
            // throw exception
            throw new EmailAlreadyExistsException(request.email());
        }

        // encode the password
        final String encodedPassword = passwordEncoder.encode(request.password());

        // convert request to entity
        final User user = User.register(
                request.email(),
                encodedPassword
        );

        // save user
        final User savedUser = userRepository.save(user);

        // convert savedUser to RegisterResponse
        return userMapper.toResponse(savedUser);

    }

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticate(request);

        AuthUserDetails userDetails = (AuthUserDetails) authentication.getPrincipal();

        validateAccountStatus(userDetails.getAccountStatus());

        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        AuthenticatedUserResponse authenticatedUser = userMapper.toAuthenticatedUserResponse(userDetails);

        return new LoginResponse(
                accessToken,
                refreshToken,
                authenticatedUser
        );

    }

    private Authentication authenticate(LoginRequest request) {

        try {
            return authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
            );
        } catch(Exception ex) {
            throw new BadCredentialsException("Invalid email or password.");
        }

    }

    private void validateAccountStatus(AccountStatus accountStatus) {

        switch (accountStatus) {
            case ACTIVE -> {
                return;
            }
            case PENDING_VERIFICATION -> {
                throw new AccountNotVerifiedException();
            }
            case LOCKED -> {
                throw new AccountLockedException();
            }
            case DISABLED -> {
                throw new AccountDisabledException();
            }
            case DELETED -> {
                    throw new AccountDeletedException();
            }
            default -> {
                    throw new IllegalStateException("Unknown account status.");
            }
        }

    }
}

