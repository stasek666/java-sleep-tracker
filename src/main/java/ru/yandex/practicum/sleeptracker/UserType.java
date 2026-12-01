package ru.yandex.practicum.sleeptracker;

public enum UserType {
    OWL("сова"),
    LARK("жаворонок"),
    PIGEON("голубь");

    private final String displayName;

    UserType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
