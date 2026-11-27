package dev.aetheris.hud;

import dev.aetheris.AetherisClient;
import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.util.math.MatrixStack;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class HudOverlay {
    public static void render(MatrixStack matrices) {
        MinecraftClient mc = AetherisClient.MC;
        if (mc.player == null || mc.options.debugEnabled) return;

        TextRenderer tr = mc.textRenderer;
        tr.drawWithShadow(matrices, "Aetheris 1.16.5", 8, 8, 0xFF22D3EE);

        Module coords = ModuleManager.getByName("CoordsHUD");
        if (coords != null && coords.isEnabled()) {
            String xyz = String.format("XYZ: %.1f / %.1f / %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            tr.drawWithShadow(matrices, xyz, 8, 20, 0xFFE2E8F0);
        }

        Module arrayList = ModuleManager.getByName("ArrayList");
        if (arrayList != null && arrayList.isEnabled()) {
            int sw = mc.getWindow().getScaledWidth();
            List<Module> active = ModuleManager.getModules().stream()
                .filter(Module::isEnabled)
                .sorted(Comparator.comparingInt((Module m) -> tr.getWidth(m.getName())).reversed())
                .collect(Collectors.toList());

            int y = 8;
            for (Module m : active) {
                int w = tr.getWidth(m.getName());
                tr.drawWithShadow(matrices, m.getName(), sw - w - 8, y, 0xFF38BDF8);
                y += 10;
            }
        }
    }
}
