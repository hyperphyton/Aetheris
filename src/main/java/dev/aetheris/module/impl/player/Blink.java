package dev.aetheris.module.impl.player;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Blink extends Module {

    public Blink() {
        super("Blink", "Замораживает вашу серверную позицию (оставляет фантома) до отключения.", Category.PLAYER, GLFW.GLFW_KEY_B, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Blink (Замораживает вашу серверную позицию (оставляет фантома) до отключения.)
    }
}
