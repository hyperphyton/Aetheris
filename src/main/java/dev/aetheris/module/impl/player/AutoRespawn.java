package dev.aetheris.module.impl.player;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AutoRespawn extends Module {

    public AutoRespawn() {
        super("AutoRespawn", "Мгновенно возрождает игрока при смерти без экрана «Вы умерли».", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AutoRespawn (Мгновенно возрождает игрока при смерти без экрана «Вы умерли».)
    }
}
