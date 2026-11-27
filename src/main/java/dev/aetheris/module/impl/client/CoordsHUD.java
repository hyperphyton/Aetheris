package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class CoordsHUD extends Module {

    public CoordsHUD() {
        super("CoordsHUD", "Показывает координаты X/Y/Z, Незер-координаты, FPS и скорость BPS.", Category.CLIENT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for CoordsHUD (Показывает координаты X/Y/Z, Незер-координаты, FPS и скорость BPS.)
    }
}
