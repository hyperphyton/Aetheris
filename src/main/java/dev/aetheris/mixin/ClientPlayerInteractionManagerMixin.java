package dev.aetheris.mixin;

import dev.aetheris.module.ModuleManager;
import dev.aetheris.module.impl.combat.Criticals;
import dev.aetheris.module.impl.combat.Reach;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"))
    private void onAttackEntity(PlayerEntity player, Entity target, CallbackInfo ci) {
        Criticals crits = ModuleManager.get(Criticals.class);
        if (crits != null && crits.isEnabled()) {
            crits.sendCritPackets();
        }
    }

    @Inject(method = "getReachDistance", at = @At("HEAD"), cancellable = true)
    private void onGetReachDistance(CallbackInfoReturnable<Float> cir) {
        Reach reach = ModuleManager.get(Reach.class);
        if (reach != null && reach.isEnabled()) {
            cir.setReturnValue((float) reach.distance.getValue());
        }
    }
}
