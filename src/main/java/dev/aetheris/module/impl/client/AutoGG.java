package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AutoGG extends Module {

    public AutoGG() {
        super("AutoGG", "Пишет сообщение в локальный чат после победы над ботом.", Category.CLIENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AutoGG (Пишет сообщение в локальный чат после победы над ботом.)
    }
}
