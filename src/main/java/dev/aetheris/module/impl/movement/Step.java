package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Step extends Module {
    public final NumberSetting height = addNumber("height", "Высота шага", 2, 1, 3.5, 0.5);

    public Step() {
        super("Step", "Мгновенно забирается на блоки и уступы без прыжка.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Step (Мгновенно забирается на блоки и уступы без прыжка.)
    }
}
