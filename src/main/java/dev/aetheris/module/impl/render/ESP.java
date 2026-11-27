package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import dev.aetheris.util.Render3DUtil;

public class ESP extends Module {
    public final ModeSetting mode = addMode("mode", "Стиль", "Box3D+2D", "Box3D+2D", "Box3D", "2D");
    public final BooleanSetting healthBar = addBoolean("healthBar", "Полоса HP", true);

    public ESP() {
        super("ESP", "Отображает 3D-рамки и 2D-контуры всех ботов сквозь стены.", Category.RENDER, GLFW.GLFW_KEY_E, true);
    }

    @Override
    public void onTick() {
        // Rendered in WorldRendererMixin via onRender3D(matrices)
    }
    public void onRender3D(MatrixStack matrices) {
        if (!isEnabled() || mc.world == null || mc.player == null) return;
        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;
            Render3DUtil.drawEntityBox(matrices, p, 0.96f, 0.25f, 0.37f, 0.95f);
        }
    }
}
