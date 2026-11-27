package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class CrystalAura extends Module {
    public final NumberSetting placeRange = addNumber("placeRange", "Радиус установки", 5, 2.5, 6.5, 0.5);
    public final NumberSetting delay = addNumber("delay", "Задержка", 180, 60, 500, 20);
    public final BooleanSetting autoObsidian = addBoolean("autoObsidian", "Авто-обсидиан", true);

    public CrystalAura() {
        super("CrystalAura", "Ставит и взрывает Кристаллы Энда рядом с враждебными ботами.", Category.COMBAT, GLFW.GLFW_KEY_C, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (System.currentTimeMillis() - lastCrystalMs < delay.getValue()) return;
        double range = placeRange.getValue();
        for (net.minecraft.entity.Entity e : mc.world.getEntities()) {
            if (e instanceof EndCrystalEntity && mc.player.distanceTo(e) <= range) {
                mc.interactionManager.attackEntity(mc.player, e);
                mc.player.swingHand(Hand.MAIN_HAND);
                lastCrystalMs = System.currentTimeMillis();
                return;
            }
        }
        for (PlayerEntity target : mc.world.getPlayers()) {
            if (target == mc.player || !target.isAlive() || mc.player.distanceTo(target) > range + 2.0) continue;
            BlockPos base = target.getBlockPos().down();
            if (mc.player.getMainHandStack().getItem() == Items.END_CRYSTAL) {
                BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(base), Direction.UP, base, false);
                mc.interactionManager.interactBlock(mc.player, mc.world, Hand.MAIN_HAND, hit);
                lastCrystalMs = System.currentTimeMillis();
                return;
            }
        }
    }
    private long lastCrystalMs = 0L;
}
