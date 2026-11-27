package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class FullBright extends Module {
    public final NumberSetting gamma = addNumber("gamma", "Гамма", 2.2, 1.2, 3.5, 0.1);

    public FullBright() {
        super("FullBright", "Максимальная гамма и освещение даже ночью и в глубоких пещерах.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.options != null) {
            mc.options.gamma = gamma.getValue() * 5.0;
        }
    }
    @Override
    public void onDisable() {
        if (mc.options != null) mc.options.gamma = 1.0;
    }
}
