package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Breadcrumbs extends Module {
    public final NumberSetting length = addNumber("length", "Длина следа", 80, 20, 200, 10);

    public Breadcrumbs() {
        super("Breadcrumbs", "Оставляет светящийся 3D-след за траекторией вашего движения.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Breadcrumbs (Оставляет светящийся 3D-след за траекторией вашего движения.)
    }
}
