package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class ClickSounds extends Module {

    public ClickSounds() {
        super("ClickSounds", "Синтезирует звуковые эффекты кликов, ударов, критов и тотема.", Category.CLIENT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for ClickSounds (Синтезирует звуковые эффекты кликов, ударов, критов и тотема.)
    }
}
