package com.pulsedesk.authservice.auth.dto.response;

import com.pulsedesk.authservice.auth.entity.AccountStatus;
import com.pulsedesk.authservice.auth.entity.Role;

import java.util.UUID;

public record AuthenticatedUserResponse(
        UUID id,
        String email,
        Role role,
        AccountStatus accountStatus
) {
}
