package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class HitBoxes extends Module {
    public final NumberSetting expand = addNumber("expand", "Расширение", 0.45, 0.1, 1.5, 0.05);

    public HitBoxes() {
        super("HitBoxes", "Визуально и физически расширяет хитбоксы всех ботов-игроков.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for HitBoxes (Визуально и физически расширяет хитбоксы всех ботов-игроков.)
    }
}
