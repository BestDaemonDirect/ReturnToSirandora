package com.bestdaemon.returntosirandora.characters.enums;

public enum CharacterClass {
    UNDEFINED("Undefined"),

    AMBUSHER("Ambusher"),
    ASSASIN("Assasin"),
    CONTROLLER("Controller"),
    MARKSMAN("Marksman"),

    TANK("Tank"),

    TRICKSTER("Trickster"),
    SUPPORT("Support");

    private String className;

    CharacterClass(String className) {
        this.className = className;

    }

    public String getDisplayName() {
        return className;
    }

}
