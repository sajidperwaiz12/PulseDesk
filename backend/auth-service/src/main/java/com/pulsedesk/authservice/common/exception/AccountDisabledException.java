package com.pulsedesk.authservice.common.exception;

public class AccountDisabledException extends RuntimeException {

    public AccountDisabledException() {
        super("Your account has been suspended.");
    }
}