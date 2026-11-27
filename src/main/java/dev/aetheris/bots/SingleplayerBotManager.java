package dev.aetheris.bots;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SingleplayerBotManager {
    private static final List<OtherClientPlayerEntity> BOTS = new ArrayList<>();
    private static int targetCount = 6;
    private static String mode = "PvP";
    private static String armorTier = "Netherite";
    private static float maxHp = 20f;
    private static boolean autoRespawn = true;
    private static String cmdPrefix = ".";
    private static int nextEntityId = -9000;

    private static final String[] NAMES = {
        "KillaMaster_16", "CrystalPvP_Bot", "NetheriteGod", "StrafeKing", "EnderGhost", "TotemPopper"
    };

    public static void configure(int count, String aggro, String armor, float hp, boolean respawn, String prefix) {
        targetCount = count;
        mode = aggro;
        armorTier = armor;
        maxHp = hp;
        autoRespawn = respawn;
        cmdPrefix = prefix;
    }

    public static void tickBots(MinecraftClient mc, int desiredCount, String aggroMode, boolean respawn) {
        if (mc.world == null || mc.player == null) return;
        targetCount = desiredCount;
        mode = aggroMode;
        autoRespawn = respawn;

        BOTS.removeIf(b -> !b.isAlive() || b.removed);

        while (BOTS.size() < targetCount) {
            spawnBot(mc);
        }
        while (BOTS.size() > targetCount) {
            OtherClientPlayerEntity last = BOTS.remove(BOTS.size() - 1);
            mc.world.removeEntity(last.getEntityId());
        }

        for (OtherClientPlayerEntity bot : BOTS) {
            Vec3d toPlayer = mc.player.getPos().subtract(bot.getPos());
            double dist = toPlayer.length();
            if (dist > 1.8 && dist < 24.0 && !mode.equalsIgnoreCase("Passive")) {
                Vec3d step = toPlayer.normalize().multiply(0.18);
                bot.updatePosition(bot.getX() + step.x, bot.getY(), bot.getZ() + step.z);
                bot.yaw = (float) (Math.toDegrees(Math.atan2(toPlayer.z, toPlayer.x)) - 90.0);
            }
        }
    }

    public static void spawnBot(MinecraftClient mc) {
        if (mc.world == null || mc.player == null) return;
        String name = NAMES[Math.abs(nextEntityId) % NAMES.length];
        GameProfile profile = new GameProfile(UUID.randomUUID(), name);
        OtherClientPlayerEntity bot = new OtherClientPlayerEntity(mc.world, profile);
        int id = nextEntityId--;
        bot.setEntityId(id);

        double angle = Math.random() * Math.PI * 2.0;
        double dist = 4.0 + Math.random() * 8.0;
        bot.updatePosition(
            mc.player.getX() + Math.cos(angle) * dist,
            mc.player.getY(),
            mc.player.getZ() + Math.sin(angle) * dist
        );
        bot.setHealth(maxHp);

        if ("Netherite".equalsIgnoreCase(armorTier)) {
            bot.equipStack(EquipmentSlot.HEAD, new ItemStack(Items.NETHERITE_HELMET));
            bot.equipStack(EquipmentSlot.CHEST, new ItemStack(Items.NETHERITE_CHESTPLATE));
            bot.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.NETHERITE_SWORD));
        } else if ("Diamond".equalsIgnoreCase(armorTier)) {
            bot.equipStack(EquipmentSlot.HEAD, new ItemStack(Items.DIAMOND_HELMET));
            bot.equipStack(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));
            bot.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.DIAMOND_SWORD));
        }

        mc.world.addEntity(id, bot);
        BOTS.add(bot);
    }

    public static void clearBots(MinecraftClient mc) {
        if (mc.world == null) return;
        for (OtherClientPlayerEntity b : BOTS) {
            mc.world.removeEntity(b.getEntityId());
        }
        BOTS.clear();
    }
}
