package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class LongJump extends Module {
    public final NumberSetting boost = addNumber("boost", "Импульс", 1.6, 1.1, 3, 0.1);

    public LongJump() {
        super("LongJump", "Добавляет горизонтальный рывок при каждом прыжке.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for LongJump (Добавляет горизонтальный рывок при каждом прыжке.)
    }
}
