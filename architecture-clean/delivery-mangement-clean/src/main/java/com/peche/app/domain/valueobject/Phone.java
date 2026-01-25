package com.peche.app.domain.valueobject;

import java.util.regex.Pattern;

public class Phone {
    private static final Pattern PHONE_PATTERN =
        Pattern.compile("^\\+?[0-9]{9,15}$");

    private final String value;

    private Phone(String value) {
        this.value = value;
    }

    public static Phone of(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }

        String cleanPhone = phone.replaceAll("[\\s()-]", "");
        if (!PHONE_PATTERN.matcher(cleanPhone).matches()) {
            throw new IllegalArgumentException("El formato del teléfono no es válido: " + phone);
        }

        return new Phone(cleanPhone);
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}

