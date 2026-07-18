package com.pulsedesk.authservice.auth.service;

import com.pulsedesk.authservice.auth.entity.User;
import com.pulsedesk.authservice.auth.repository.UserRepository;
import com.pulsedesk.authservice.common.helper.AuthUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(
                        email.trim().toLowerCase(Locale.ROOT)
                )
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found.")
                );

        return AuthUserDetails.from(user);
    }
}