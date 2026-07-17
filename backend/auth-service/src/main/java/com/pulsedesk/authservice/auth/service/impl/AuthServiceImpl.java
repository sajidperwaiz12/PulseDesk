package com.pulsedesk.authservice.auth.service.impl;

import com.pulsedesk.authservice.auth.dto.request.RegisterRequest;
import com.pulsedesk.authservice.auth.dto.response.RegisterResponse;
import com.pulsedesk.authservice.auth.entity.User;
import com.pulsedesk.authservice.auth.mapper.UserMapper;
import com.pulsedesk.authservice.auth.repository.UserRepository;
import com.pulsedesk.authservice.auth.service.AuthService;
import com.pulsedesk.authservice.common.exception.EmailAlreadyExistsException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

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

}

