package com.kujacic.termintasy.model;

public enum PlayerPosition {
    DEFENCE("DEF"),
    MIDFIELDER("MID"),
    GOALKEEPER("GK"),
    ATTACK("ATK");

    private final String value;

    PlayerPosition(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
