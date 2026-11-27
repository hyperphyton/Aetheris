package dev.aetheris.mixin;

import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
    @Shadow private int itemUseCooldown;

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTickHead(CallbackInfo ci) {
        Module fastPlace = ModuleManager.getByName("FastPlace");
        if (fastPlace != null && fastPlace.isEnabled()) {
            this.itemUseCooldown = 0;
        }
    }
}
