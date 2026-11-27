package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Sprint extends Module {
    public final BooleanSetting omni = addBoolean("omni", "Omni-Sprint", true);

    public Sprint() {
        super("Sprint", "Автоматический всенаправленный спринт без нажатия Ctrl.", Category.MOVEMENT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        boolean moving = mc.player.forwardSpeed != 0 || (omni.getValue() && mc.player.sidewaysSpeed != 0);
        if (moving && !mc.player.isSneaking() && mc.player.getHungerManager().getFoodLevel() > 6) {
            mc.player.setSprinting(true);
        }
    }
}
