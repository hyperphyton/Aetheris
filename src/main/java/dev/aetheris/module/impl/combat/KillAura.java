package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class KillAura extends Module {
    public final NumberSetting range = addNumber("range", "Дистанция", 4.2, 3, 6.5, 0.1);
    public final NumberSetting aps = addNumber("aps", "Ударов/сек", 12, 1, 20, 1);
    public final NumberSetting fov = addNumber("fov", "Угол обзора", 360, 30, 360, 10);
    public final ModeSetting mode = addMode("mode", "Режим", "Switch", "Switch", "Single", "Multi");
    public final BooleanSetting cooldown116 = addBoolean("cooldown116", "Задержка 1.16.5", false);
    public final BooleanSetting rotations = addBoolean("rotations", "Ротация головы", true);

    public KillAura() {
        super("KillAura", "Автоматически атакует ближайших ботов-игроков в заданном радиусе.", Category.COMBAT, GLFW.GLFW_KEY_R, true);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        double r = range.getValue();
        boolean useCd = cooldown116.getValue();
        if (useCd && mc.player.getAttackCooldownProgress(0.5f) < 0.98f) return;
        if (!useCd && System.currentTimeMillis() - lastHitMs < (long)(1000.0 / Math.max(1.0, aps.getValue()))) return;

        List<LivingEntity> targets = StreamSupport.stream(mc.world.getEntities().spliterator(), false)
            .filter(e -> e instanceof PlayerEntity && e != mc.player && e.isAlive())
            .map(e -> (LivingEntity) e)
            .filter(e -> mc.player.distanceTo(e) <= r)
            .sorted(Comparator.comparingDouble(e -> mc.player.distanceTo(e)))
            .collect(Collectors.toList());

        if (targets.isEmpty()) return;
        if (mode.is("Multi")) {
            for (int i = 0; i < Math.min(3, targets.size()); i++) {
                attackTarget(targets.get(i));
            }
        } else {
            attackTarget(targets.get(0));
        }
        lastHitMs = System.currentTimeMillis();
    }
    private long lastHitMs = 0L;

    private void attackTarget(LivingEntity target) {
        if (rotations.getValue() && mc.player != null) {
            double dx = target.getX() - mc.player.getX();
            double dy = (target.getY() + target.getEyeHeight(target.getPose()) * 0.75) - mc.player.getEyeY();
            double dz = target.getZ() - mc.player.getZ();
            double dist = Math.sqrt(dx * dx + dz * dz);
            mc.player.yaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
            mc.player.pitch = (float) (-Math.toDegrees(Math.atan2(dy, dist)));
        }
        mc.interactionManager.attackEntity(mc.player, target);
        mc.player.swingHand(Hand.MAIN_HAND);
    }
}
