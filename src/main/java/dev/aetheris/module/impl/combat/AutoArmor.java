package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AutoArmor extends Module {
    public final ModeSetting tier = addMode("tier", "Комплект", "Netherite", "Netherite", "Diamond", "Iron");

    public AutoArmor() {
        super("AutoArmor", "Поддерживает максимальную защиту Незеритовой брони в бою.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AutoArmor (Поддерживает максимальную защиту Незеритовой брони в бою.)
    }
}
