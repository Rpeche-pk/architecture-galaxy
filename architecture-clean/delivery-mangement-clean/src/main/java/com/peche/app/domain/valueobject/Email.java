package com.peche.app.domain.valueobject;

import java.util.regex.Pattern;

public class Email {
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private final String value;

    private Email(String value) {
        this.value = value;
    }

    public static Email of(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede estar vacío");
        }

        String trimmedEmail = email.trim().toLowerCase();
        if (!EMAIL_PATTERN.matcher(trimmedEmail).matches()) {
            throw new IllegalArgumentException("El formato del email no es válido: " + email);
        }

        return new Email(trimmedEmail);
    }

    public String getValue() {
        return value;
    }


    @Override
    public String toString() {
        return value;
    }
}

