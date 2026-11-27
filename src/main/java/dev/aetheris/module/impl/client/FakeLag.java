package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class FakeLag extends Module {
    public final NumberSetting latency = addNumber("latency", "Задержка", 220, 50, 600, 30);

    public FakeLag() {
        super("FakeLag", "Имитирует задержку пакетов обновления позиций ботов.", Category.CLIENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for FakeLag (Имитирует задержку пакетов обновления позиций ботов.)
    }
}
