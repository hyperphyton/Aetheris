package dev.aetheris.module;

import dev.aetheris.config.ConfigManager;
import dev.aetheris.module.Setting.*;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    protected static final MinecraftClient mc = MinecraftClient.getInstance();
    private final String name;
    private final String description;
    private final Category category;
    private int keyCode;
    private boolean enabled;
    private boolean wasKeyDown = false;
    private final List<Setting> settings = new ArrayList<>();

    protected Module(String name, String description, Category category, int keyCode, boolean defaultEnabled) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.keyCode = keyCode;
        this.enabled = defaultEnabled;
    }

    protected NumberSetting addNumber(String k, String l, double v, double min, double max, double step) {
        NumberSetting s = new NumberSetting(k, l, v, min, max, step);
        settings.add(s);
        return s;
    }

    protected ModeSetting addMode(String k, String l, String def, String... opts) {
        ModeSetting s = new ModeSetting(k, l, def, opts);
        settings.add(s);
        return s;
    }

    protected BooleanSetting addBoolean(String k, String l, boolean v) {
        BooleanSetting s = new BooleanSetting(k, l, v);
        settings.add(s);
        return s;
    }

    public void toggle() { setEnabled(!enabled); }

    public void setEnabled(boolean state) {
        if (this.enabled == state) return;
        this.enabled = state;
        if (state) onEnable(); else onDisable();
        ConfigManager.save();
    }

    public boolean isKeyPressed() {
        if (keyCode <= 0 || mc.currentScreen != null) return false;
        boolean down = GLFW.glfwGetKey(mc.getWindow().getHandle(), keyCode) == GLFW.GLFW_PRESS;
        boolean justPressed = down && !wasKeyDown;
        wasKeyDown = down;
        return justPressed;
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public int getKeyCode() { return keyCode; }
    public void setKeyCode(int keyCode) { this.keyCode = keyCode; }
    public List<Setting> getSettings() { return settings; }
}
