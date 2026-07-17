package com.pulsedesk.authservice.common.validation.validator;

import com.pulsedesk.authservice.common.validation.annotation.StrongPassword;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

    private static final int MIN_PASSWORD_LENGTH = 8;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if (value == null || value.isBlank()) {
            return true;
        }

        // validation logic ...
        if (!hasMinimumLength(value)) {
            return buildViolation(
                    context,
                    "Password must contain at least 8 characters,"
            );
        }

        if (!hasUppercase(value)) {
            return buildViolation(
                    context,
                    "Password must contain at least one uppercase letter."
            );
        }

        if (!hasLowercase(value)) {
            return buildViolation(
                    context,
                    "Password must contain at least one lowercase letter."
            );
        }

        if (!hasDigit(value)) {
            return buildViolation(
                    context,
                    "Password must contain at least one digit."
            );
        }

        if (!hasSpecialCharacter(value)) {
            return buildViolation(
                    context,
                    "Password must contain at least one special character."
            );
        }

        return true;

    }

    private boolean hasUppercase(String password) {

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                return true;
            }
        }

        return false;

    }

    private boolean hasLowercase(String password) {

        for (char ch : password.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                return true;
            }
        }

        return false;

    }

    private boolean hasDigit(String password) {

        for (char ch : password.toCharArray()) {
            if (Character.isDigit(ch)) {
                return true;
            }
        }

        return false;

    }

    private boolean hasSpecialCharacter(String password) {

        for (char ch : password.toCharArray()) {
            if (!Character.isLetterOrDigit(ch)) {
                return true;
            }
        }

        return false;

    }

    private boolean hasMinimumLength(String password) {
        return password.length() >= MIN_PASSWORD_LENGTH;
    }

    private boolean buildViolation(
            ConstraintValidatorContext context,
            String message
    ) {

        context.disableDefaultConstraintViolation();

        context.buildConstraintViolationWithTemplate(message)
                .addConstraintViolation();

        return false;

    }

}

