package dev.aetheris.module.impl.movement;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Flight extends Module {
    public final NumberSetting speed = addNumber("speed", "Скорость полёта", 14, 4, 35, 1);
    public final ModeSetting mode = addMode("mode", "Режим", "Vanilla", "Vanilla", "Glide", "Jetpack");

    public Flight() {
        super("Flight", "Позволяет свободно летать в 3D-пространстве (Space вверх, Shift вниз).", Category.MOVEMENT, GLFW.GLFW_KEY_F, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        mc.player.abilities.flying = true;
        mc.player.abilities.setFlySpeed((float) (speed.getValue() * 0.005));
        if (mode.is("Glide") && !mc.options.keyJump.isPressed()) {
            mc.player.setVelocity(mc.player.getVelocity().x, -0.05, mc.player.getVelocity().z);
        }
    }
    @Override
    public void onDisable() {
        if (mc.player != null && !mc.player.isCreative() && !mc.player.isSpectator()) {
            mc.player.abilities.flying = false;
            mc.player.abilities.allowFlying = false;
        }
    }
}
