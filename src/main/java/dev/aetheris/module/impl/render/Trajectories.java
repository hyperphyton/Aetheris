package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Trajectories extends Module {

    public Trajectories() {
        super("Trajectories", "Показывает параболическую дугу броска Жемчуга Энда и стрел.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Trajectories (Показывает параболическую дугу броска Жемчуга Энда и стрел.)
    }
}
