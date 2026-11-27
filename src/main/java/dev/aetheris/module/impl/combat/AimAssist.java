package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AimAssist extends Module {
    public final NumberSetting speed = addNumber("speed", "Плавность", 8, 1, 20, 1);
    public final NumberSetting fov = addNumber("fov", "FOV захвата", 90, 20, 180, 5);

    public AimAssist() {
        super("AimAssist", "Плавно доводит камеру до ближайшего бота в зоне видимости.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AimAssist (Плавно доводит камеру до ближайшего бота в зоне видимости.)
    }
}
