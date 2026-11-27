package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Reach extends Module {
    public final NumberSetting distance = addNumber("distance", "Дальность", 5, 3, 7, 0.1);

    public Reach() {
        super("Reach", "Увеличивает дальность атаки и взаимодействия с блоками.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Reach (Увеличивает дальность атаки и взаимодействия с блоками.)
    }
}
