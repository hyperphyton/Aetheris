package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Nuker extends Module {
    public final NumberSetting radius = addNumber("radius", "Радиус", 2.5, 1.5, 4.5, 0.5);
    public final NumberSetting rate = addNumber("rate", "Блоков/сек", 8, 2, 20, 2);

    public Nuker() {
        super("Nuker", "Автоматически ломает блоки в радиусе вокруг игрока.", Category.WORLD, GLFW.GLFW_KEY_N, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Nuker (Автоматически ломает блоки в радиусе вокруг игрока.)
    }
}
