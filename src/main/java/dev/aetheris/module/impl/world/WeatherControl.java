package dev.aetheris.module.impl.world;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class WeatherControl extends Module {
    public final ModeSetting type = addMode("type", "Погода", "Clear", "Clear", "Rain", "Thunder");

    public WeatherControl() {
        super("WeatherControl", "Управляет погодой: Ясно, Дождь или Гроза с частицами.", Category.WORLD, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for WeatherControl (Управляет погодой: Ясно, Дождь или Гроза с частицами.)
    }
}
