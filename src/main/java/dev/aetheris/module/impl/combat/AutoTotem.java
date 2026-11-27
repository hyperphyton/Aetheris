package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem extends Module {
    public final NumberSetting healthThreshold = addNumber("healthThreshold", "Порог HP", 6, 2, 16, 1);

    public AutoTotem() {
        super("AutoTotem", "Автоматически использует Тотем бессмертия при смертельном уроне.", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.interactionManager == null) return;
        if (mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING) return;
        if (mc.player.getHealth() + mc.player.getAbsorptionAmount() > healthThreshold.getValue()) return;

        for (int i = 0; i < 36; i++) {
            if (mc.player.inventory.getStack(i).getItem() == Items.TOTEM_OF_UNDYING) {
                int slot = i < 9 ? i + 36 : i;
                mc.interactionManager.clickSlot(0, slot, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(0, 45, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(0, slot, 0, SlotActionType.PICKUP, mc.player);
                break;
            }
        }
    }
}
