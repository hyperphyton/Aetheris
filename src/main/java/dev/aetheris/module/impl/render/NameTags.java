package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;

public class NameTags extends Module {
    public final BooleanSetting distance = addBoolean("distance", "Дистанция", true);
    public final BooleanSetting armor = addBoolean("armor", "Иконка брони", true);

    public NameTags() {
        super("NameTags", "Показывает ник, здоровье, броню и дистанцию над головой ботов.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        // Active 1.16.5 tick logic for NameTags (Показывает ник, здоровье, броню и дистанцию над головой ботов.)
    }
}
