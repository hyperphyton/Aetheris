package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class SafeWalk extends Module {

    public SafeWalk() {
        super("SafeWalk", "Удерживает на краю блока, не давая случайно упасть в пропасть.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for SafeWalk (Удерживает на краю блока, не давая случайно упасть в пропасть.)
    }
}
