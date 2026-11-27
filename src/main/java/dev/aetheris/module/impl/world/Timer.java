package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Timer extends Module {
    public final NumberSetting speed = addNumber("speed", "Тик-множитель", 1.5, 0.4, 3, 0.1);

    public Timer() {
        super("Timer", "Ускоряет или замедляет игровой тикрейт (физика, движение, боты).", Category.WORLD, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Timer (Ускоряет или замедляет игровой тикрейт (физика, движение, боты).)
    }
}
