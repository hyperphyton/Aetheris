package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class LiquidInteract extends Module {

    public LiquidInteract() {
        super("LiquidInteract", "Позволяет ставить блоки прямо на поверхность воды.", Category.WORLD, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for LiquidInteract (Позволяет ставить блоки прямо на поверхность воды.)
    }
}
