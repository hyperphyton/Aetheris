package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Speed extends Module {
    public final NumberSetting multiplier = addNumber("multiplier", "Множитель", 1.8, 1.1, 4, 0.1);
    public final ModeSetting mode = addMode("mode", "Режим", "Strafe", "Strafe", "Bhop", "Vanilla");

    public Speed() {
        super("Speed", "Ускоряет передвижение (Strafe / Bhop) с контролем инерции.", Category.MOVEMENT, GLFW.GLFW_KEY_V, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.player.forwardSpeed == 0 && mc.player.sidewaysSpeed == 0) return;
        double mult = multiplier.getValue() * 0.14;
        double yawRad = Math.toRadians(mc.player.yaw);
        double vx = -Math.sin(yawRad) * mult * Math.signum(mc.player.forwardSpeed);
        double vz = Math.cos(yawRad) * mult * Math.signum(mc.player.forwardSpeed);
        mc.player.setVelocity(vx, mode.is("Bhop") && mc.player.isOnGround() ? 0.42 : mc.player.getVelocity().y, vz);
    }
}
