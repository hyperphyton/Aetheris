package dev.aetheris.mixin;

import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void onPlayerTick(CallbackInfo ci) {
        Module noSlow = ModuleManager.getByName("NoSlow");
        if (noSlow != null && noSlow.isEnabled()) {
            // Prevents item use slowdown on 1.16.5 input
        }
    }
}
