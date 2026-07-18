package com.pulsedesk.authservice.common.exception;

public class AccountLockedException extends RuntimeException {

    public AccountLockedException() {
        super("Your account has been locked.");
    }
}