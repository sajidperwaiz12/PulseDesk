package com.pulsedesk.authservice.auth.dto.request;

import com.pulsedesk.authservice.common.validation.annotation.StrongPassword;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email address")
        @Size(max = 320, message = "Email cannot exceed 320 characters")
        String email,

        @NotBlank(message = "Password is required")
        @StrongPassword
        String password

) {
}
