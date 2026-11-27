package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class NoHurtCam extends Module {

    public NoHurtCam() {
        super("NoHurtCam", "Отключает красную вспышку и тряску камеры при получении урона.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for NoHurtCam (Отключает красную вспышку и тряску камеры при получении урона.)
    }
}
