package com.pulsedesk.authservice.common.security.jwt;

public final class JwtConstants {

    public static final String EMAIL = "email";
    public static final String ROLE = "role";

    private JwtConstants() {
        throw new AssertionError("Utility class should not be instantiated.");
    }

}

