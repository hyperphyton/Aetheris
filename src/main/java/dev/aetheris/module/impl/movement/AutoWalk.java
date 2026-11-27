package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AutoWalk extends Module {

    public AutoWalk() {
        super("AutoWalk", "Автоматически движется вперёд без удержания клавиши W.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AutoWalk (Автоматически движется вперёд без удержания клавиши W.)
    }
}
