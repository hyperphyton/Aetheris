package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class ChestESP extends Module {
    public final BooleanSetting tracers = addBoolean("tracers", "Линии к сундукам", false);

    public ChestESP() {
        super("ChestESP", "Выделяет все сундуки с лутом яркими контурами сквозь ландшафт.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for ChestESP (Выделяет все сундуки с лутом яркими контурами сквозь ландшафт.)
    }
}
