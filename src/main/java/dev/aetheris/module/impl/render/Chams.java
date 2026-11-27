package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Chams extends Module {
    public final BooleanSetting throughWalls = addBoolean("throughWalls", "Сквозь стены", true);

    public Chams() {
        super("Chams", "Заливает модели ботов ярким неоновым силуэтом поверх блоков.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for Chams (Заливает модели ботов ярким неоновым силуэтом поверх блоков.)
    }
}
