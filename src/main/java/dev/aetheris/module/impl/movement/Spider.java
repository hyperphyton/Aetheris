package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Spider extends Module {
    public final NumberSetting climbSpeed = addNumber("climbSpeed", "Скорость подъёма", 6.5, 3, 14, 0.5);

    public Spider() {
        super("Spider", "Позволяет взбираться по вертикальным стенам блоков.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Spider (Позволяет взбираться по вертикальным стенам блоков.)
    }
}
