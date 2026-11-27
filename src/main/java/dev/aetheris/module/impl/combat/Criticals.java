package dev.aetheris.module.impl.combat;

import dev.aetheris.module.Category;
import dev.aetheris.module.Module;
import dev.aetheris.module.Setting.*;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public class Criticals extends Module {
    public final ModeSetting mode = addMode("mode", "Режим", "Packet", "Packet", "MiniJump", "Jump");

    public Criticals() {
        super("Criticals", "Имитирует микро-прыжок для 100% критических ударов (1.5x урон).", Category.COMBAT, GLFW.GLFW_KEY_UNKNOWN, false);
    }

    @Override
    public void onTick() {
        // Packet criticals invoked on AttackEntity in ClientPlayerEntityMixin
    }
    public void sendCritPackets() {
        if (mc.player == null || !mc.player.isOnGround() || mc.getNetworkHandler() == null) return;
        if (mode.is("Jump")) {
            mc.player.jump();
            return;
        }
        double x = mc.player.getX();
        double y = mc.player.getY();
        double z = mc.player.getZ();
        mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionOnly(x, y + 0.0625, z, false));
        mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.PositionOnly(x, y, z, false));
    }
}
