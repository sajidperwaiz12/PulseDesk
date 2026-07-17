package com.pulsedesk.authservice.auth.dto.response;

import com.pulsedesk.authservice.auth.entity.AccountStatus;

import java.util.UUID;

public record RegisterResponse(

        UUID id,

        String email,

        AccountStatus accountStatus

) {
}
