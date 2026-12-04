package edu.oop.guild.model;

/** Kinds of magical packages the guild can deliver, each with a display label. */
public enum PackageType {
    FOOD("Snack crate"),
    POTION("Potion case"),
    ARTIFACT("Ancient artifact");

    private final String label;

    PackageType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
