package com.pulsedesk.authservice.auth.dto.response;

public record LoginResponse(
        String accessToken,
        String refreshToken,
        AuthenticatedUserResponse user
) {
}
