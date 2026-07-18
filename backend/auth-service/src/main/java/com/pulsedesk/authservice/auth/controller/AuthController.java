package com.pulsedesk.authservice.auth.controller;

import com.pulsedesk.authservice.auth.dto.request.LoginRequest;
import com.pulsedesk.authservice.auth.dto.request.RegisterRequest;
import com.pulsedesk.authservice.auth.dto.response.LoginResponse;
import com.pulsedesk.authservice.auth.dto.response.RegisterResponse;
import com.pulsedesk.authservice.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public String me() {
        return SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal().toString();
    }

}

