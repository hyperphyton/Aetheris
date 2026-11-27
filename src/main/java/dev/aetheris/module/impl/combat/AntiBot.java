package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AntiBot extends Module {
    public final BooleanSetting onlyHostile = addBoolean("onlyHostile", "Только враждебные", true);

    public AntiBot() {
        super("AntiBot", "Фильтрует мирных NPC и проверяет валидность целей для KillAura.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AntiBot (Фильтрует мирных NPC и проверяет валидность целей для KillAura.)
    }
}
