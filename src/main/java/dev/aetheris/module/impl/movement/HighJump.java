package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class HighJump extends Module {
    public final NumberSetting boost = addNumber("boost", "Сила прыжка", 1.8, 1.2, 3.5, 0.1);

    public HighJump() {
        super("HighJump", "Многократно увеличивает высоту каждого прыжка.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for HighJump (Многократно увеличивает высоту каждого прыжка.)
    }
}
