package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Phase extends Module {
    public final ModeSetting mode = addMode("mode", "Режим", "NoClip", "NoClip", "Skip");

    public Phase() {
        super("Phase", "NoClip — прохождение сквозь любые твёрдые блоки и стены.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Phase (NoClip — прохождение сквозь любые твёрдые блоки и стены.)
    }
}
