package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class TriggerBot extends Module {
    public final NumberSetting delay = addNumber("delay", "Задержка удара", 90, 40, 600, 10);

    public TriggerBot() {
        super("TriggerBot", "Бьёт бота автоматически при наведении прицела на его хитбокс.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for TriggerBot (Бьёт бота автоматически при наведении прицела на его хитбокс.)
    }
}
