package dev.aetheris.module.impl.client;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class Panic extends Module {

    public Panic() {
        super("Panic", "Мгновенно отключает все боевые и визуальные читы одной кнопкой.", Category.CLIENT, GLFW.GLFW_KEY_P, false);
    }

    @Override
    public void onTick() {
        dev.aetheris.module.ModuleManager.disableAllCombatAndVisuals();
        setEnabled(false);
    }
}
