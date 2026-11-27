package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AutoFarm extends Module {

    public AutoFarm() {
        super("AutoFarm", "Автоматически собирает листву и древесину поблизости.", Category.WORLD, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AutoFarm (Автоматически собирает листву и древесину поблизости.)
    }
}
