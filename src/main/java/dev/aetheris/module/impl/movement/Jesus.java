package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Jesus extends Module {
    public final ModeSetting mode = addMode("mode", "Режим", "Solid", "Solid", "Dolphin");

    public Jesus() {
        super("Jesus", "Позволяет ходить и прыгать по поверхности воды как по твёрдым блокам.", Category.MOVEMENT, GLFW.GLFW_KEY_J, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Jesus (Позволяет ходить и прыгать по поверхности воды как по твёрдым блокам.)
    }
}
