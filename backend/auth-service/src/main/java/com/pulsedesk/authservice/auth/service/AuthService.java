package com.pulsedesk.authservice.auth.service;

import com.pulsedesk.authservice.auth.dto.request.LoginRequest;
import com.pulsedesk.authservice.auth.dto.request.RegisterRequest;
import com.pulsedesk.authservice.auth.dto.response.LoginResponse;
import com.pulsedesk.authservice.auth.dto.response.RegisterResponse;
import jakarta.validation.Valid;

public interface AuthService {
    RegisterResponse register(@Valid RegisterRequest request);

    LoginResponse login(@Valid LoginRequest request);
}
