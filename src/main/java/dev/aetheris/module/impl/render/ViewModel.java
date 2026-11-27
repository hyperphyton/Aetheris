package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class ViewModel extends Module {
    public final NumberSetting fov = addNumber("fov", "Угол обзора FOV", 80, 60, 115, 5);
    public final NumberSetting scale = addNumber("scale", "Размер руки", 1, 0.6, 1.4, 0.05);

    public ViewModel() {
        super("ViewModel", "Настраивает положение и размер оружия от первого лица.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for ViewModel (Настраивает положение и размер оружия от первого лица.)
    }
}
