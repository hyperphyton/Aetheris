package dev.aetheris.mixin;

import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.Packet;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public class ClientConnectionMixin {
    @Inject(method = "handlePacket", at = @At("HEAD"), cancellable = true)
    private static <T extends PacketListener> void onHandlePacket(Packet<T> packet, PacketListener listener, CallbackInfo ci) {
        Module velocity = ModuleManager.getByName("Velocity");
        if (velocity != null && velocity.isEnabled()) {
            if (packet instanceof EntityVelocityUpdateS2CPacket || packet instanceof ExplosionS2CPacket) {
                ci.cancel();
            }
        }
    }
}
