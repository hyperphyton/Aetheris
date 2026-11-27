package dev.aetheris.module;

public enum Category {
    COMBAT("Бой"),
    MOVEMENT("Движение"),
    RENDER("Визуалы"),
    PLAYER("Игрок"),
    WORLD("Мир"),
    CLIENT("Клиент и Боты");

    public final String label;

    Category(String label) {
        this.label = label;
    }
}
