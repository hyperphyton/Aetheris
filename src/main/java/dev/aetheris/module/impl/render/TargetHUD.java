package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class TargetHUD extends Module {

    public TargetHUD() {
        super("TargetHUD", "Выводит карточку текущей цели KillAura с HP и бронёй на экран.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for TargetHUD (Выводит карточку текущей цели KillAura с HP и бронёй на экран.)
    }
}
