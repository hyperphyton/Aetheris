package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class ArrayList extends Module {
    public final BooleanSetting rainbow = addBoolean("rainbow", "Перелив цвета", false);

    public ArrayList() {
        super("ArrayList", "Отображает список всех активных модулей в правом верхнем углу.", Category.CLIENT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for ArrayList (Отображает список всех активных модулей в правом верхнем углу.)
    }
}
