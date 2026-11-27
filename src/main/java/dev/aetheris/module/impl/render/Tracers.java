package dev.aetheris.module.impl.render;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import dev.aetheris.util.Render3DUtil;

public class Tracers extends Module {
    public final ModeSetting stem = addMode("stem", "Точка цели", "Feet", "Feet", "Chest", "Head");

    public Tracers() {
        super("Tracers", "Рисует 3D-линии от центра экрана к каждому боту-игроку.", Category.RENDER, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        // Rendered in WorldRendererMixin via onRender3D(matrices)
    }
    public void onRender3D(MatrixStack matrices) {
        if (!isEnabled() || mc.world == null || mc.player == null) return;
        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;
            Render3DUtil.drawTracerLine(matrices, p, 0.13f, 0.83f, 0.93f, 0.85f);
        }
    }
}
