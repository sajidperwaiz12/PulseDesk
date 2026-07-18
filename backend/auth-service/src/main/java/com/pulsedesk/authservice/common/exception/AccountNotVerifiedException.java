package com.pulsedesk.authservice.common.exception;

public class AccountNotVerifiedException extends RuntimeException {

    public AccountNotVerifiedException() {
        super("Your account is not yet verified.");
    }
}