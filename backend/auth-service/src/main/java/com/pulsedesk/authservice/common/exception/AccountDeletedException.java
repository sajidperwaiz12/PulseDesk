package com.pulsedesk.authservice.common.exception;

public class AccountDeletedException extends RuntimeException {

    public AccountDeletedException() {
        super("Your account has been deleted.");
    }
}