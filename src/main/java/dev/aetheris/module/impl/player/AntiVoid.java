package dev.aetheris.module.impl.player;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AntiVoid extends Module {
    public final NumberSetting minY = addNumber("minY", "Граница Y", -2, -10, 4, 1);

    public AntiVoid() {
        super("AntiVoid", "Автоматически подбрасывает обратно наверх при падении в бездну.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AntiVoid (Автоматически подбрасывает обратно наверх при падении в бездну.)
    }
}
