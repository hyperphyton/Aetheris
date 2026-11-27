package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class BlockESP extends Module {

    public BlockESP() {
        super("BlockESP", "Подсвечивает особые блоки: Обсидиан, Светокамень и ТНТ.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for BlockESP (Подсвечивает особые блоки: Обсидиан, Светокамень и ТНТ.)
    }
}
