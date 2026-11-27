package dev.aetheris.gui;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import dev.aetheris.module.Setting;
import dev.aetheris.module.Setting.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;
import java.util.List;

public class ClickGuiScreen extends Screen {
    private Module expandedModule = null;

    public ClickGuiScreen() {
        super(new LiteralText("Aetheris 1.16.5 ClickGUI"));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        fill(matrices, 0, 0, this.width, this.height, 0x88090B10);
        int colW = 112;
        int gap = 8;
        int startX = Math.max(12, (this.width - (Category.values().length * (colW + gap))) / 2);

        Category[] cats = Category.values();
        for (int c = 0; c < cats.length; c++) {
            Category cat = cats[c];
            int x = startX + c * (colW + gap);
            int y = 26;

            // Category header
            fill(matrices, x, y, x + colW, y + 20, 0xEE101726);
            drawCenteredString(matrices, this.textRenderer, cat.label, x + colW / 2, y + 6, 0xFF22D3EE);
            y += 22;

            List<Module> mods = ModuleManager.getByCategory(cat);
            for (Module m : mods) {
                int bg = m.isEnabled() ? 0xDD0E7490 : 0xDD111622;
                int fg = m.isEnabled() ? 0xFFFFFFFF : 0xFF94A3B8;
                fill(matrices, x, y, x + colW, y + 16, bg);
                this.textRenderer.drawWithShadow(matrices, m.getName(), x + 5, y + 4, fg);
                y += 17;

                if (expandedModule == m) {
                    for (Setting s : m.getSettings()) {
                        fill(matrices, x + 2, y, x + colW - 2, y + 14, 0xEE0B0E16);
                        String txt = s.label;
                        if (s instanceof NumberSetting) {
                            txt = s.label + ": " + String.format("%.1f", ((NumberSetting) s).getValue());
                        } else if (s instanceof ModeSetting) {
                            txt = s.label + ": " + ((ModeSetting) s).getMode();
                        } else if (s instanceof BooleanSetting) {
                            txt = s.label + ": " + (((BooleanSetting) s).getValue() ? "ON" : "OFF");
                        }
                        this.textRenderer.drawWithShadow(matrices, txt, x + 5, y + 3, 0xFFCBD5E1);
                        y += 15;
                    }
                }
            }
        }
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int colW = 112;
        int gap = 8;
        int startX = Math.max(12, (this.width - (Category.values().length * (colW + gap))) / 2);

        Category[] cats = Category.values();
        for (int c = 0; c < cats.length; c++) {
            int x = startX + c * (colW + gap);
            int y = 48;
            for (Module m : ModuleManager.getByCategory(cats[c])) {
                if (mouseX >= x && mouseX <= x + colW && mouseY >= y && mouseY <= y + 16) {
                    if (button == 0) m.toggle();
                    else if (button == 1) expandedModule = (expandedModule == m ? null : m);
                    return true;
                }
                y += 17;
                if (expandedModule == m) {
                    for (Setting s : m.getSettings()) {
                        if (mouseX >= x && mouseX <= x + colW && mouseY >= y && mouseY <= y + 14) {
                            if (s instanceof BooleanSetting) ((BooleanSetting) s).toggle();
                            else if (s instanceof ModeSetting) ((ModeSetting) s).cycle();
                            else if (s instanceof NumberSetting) {
                                NumberSetting ns = (NumberSetting) s;
                                double ratio = Math.max(0, Math.min(1, (mouseX - x) / colW));
                                ns.setValue(ns.min + ratio * (ns.max - ns.min));
                            }
                            return true;
                        }
                        y += 15;
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
