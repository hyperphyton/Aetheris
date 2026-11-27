package dev.aetheris.module.impl.player;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class AutoEat extends Module {
    public final NumberSetting minHp = addNumber("minHp", "Есть при HP <=", 12, 4, 18, 1);

    public AutoEat() {
        super("AutoEat", "Автоматически съедает Золотое яблоко при низком HP или голоде.", Category.PLAYER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for AutoEat (Автоматически съедает Золотое яблоко при низком HP или голоде.)
    }
}
