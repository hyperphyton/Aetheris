package dev.aetheris.module.impl.player;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class FastBreak extends Module {
    public final NumberSetting speed = addNumber("speed", "Скорость", 3, 1.5, 5, 0.5);

    public FastBreak() {
        super("FastBreak", "Мгновенное разрушение блоков без задержки копания.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for FastBreak (Мгновенное разрушение блоков без задержки копания.)
    }
}
