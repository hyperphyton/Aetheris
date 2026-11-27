package dev.aetheris.module.impl.player;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AntiHunger extends Module {

    public AntiHunger() {
        super("AntiHunger", "Блокирует трату сытости при спринте и прыжках.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AntiHunger (Блокирует трату сытости при спринте и прыжках.)
    }
}
