package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class ChestStealer extends Module {
    public final NumberSetting range = addNumber("range", "Радиус", 4, 2, 6, 0.5);

    public ChestStealer() {
        super("ChestStealer", "Автоматически забирает ресурсы из сундуков при приближении.", Category.WORLD, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for ChestStealer (Автоматически забирает ресурсы из сундуков при приближении.)
    }
}
