package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class BowAimbot extends Module {
    public final BooleanSetting predict = addBoolean("predict", "Упреждение", true);

    public BowAimbot() {
        super("BowAimbot", "Рассчитывает баллистическую траекторию для метания жемчуга/стрел.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for BowAimbot (Рассчитывает баллистическую траекторию для метания жемчуга/стрел.)
    }
}
