package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Freecam extends Module {
    public final NumberSetting speed = addNumber("speed", "Скорость камеры", 16, 5, 40, 1);

    public Freecam() {
        super("Freecam", "Отделяет камеру от тела игрока для разведки мира сквозь стены.", Category.RENDER, GLFW.GLFW_KEY_U, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Freecam (Отделяет камеру от тела игрока для разведки мира сквозь стены.)
    }
}
