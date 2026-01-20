package com.kujacic.termintasy.model;

public enum LeagueType {
    FOOTBALL("FOOTBALL"),
    BASKETBALL("BASKETBALL");

    private final String value;

    LeagueType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
