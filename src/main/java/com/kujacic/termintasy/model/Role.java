package com.kujacic.termintasy.model;

public enum Role {
    Admin("ADMIN"),
    USER("USER");

    private final String value;

    Role(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
