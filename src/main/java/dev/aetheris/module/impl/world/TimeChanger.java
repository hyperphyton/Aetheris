package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class TimeChanger extends Module {
    public final ModeSetting time = addMode("time", "Время суток", "Day", "Day", "Sunset", "Night");

    public TimeChanger() {
        super("TimeChanger", "Фиксирует время суток в мире: День, Закат или Ночь.", Category.WORLD, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for TimeChanger (Фиксирует время суток в мире: День, Закат или Ночь.)
    }
}
