package dev.aetheris.mixin;

import dev.aetheris.module.ModuleManager;
import dev.aetheris.module.impl.render.ESP;
import dev.aetheris.module.impl.render.Tracers;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "render", at = @At("RETURN"))
    private void onWorldRender(MatrixStack matrices, float tickDelta, long limitTime, boolean renderBlockOutline,
                               Camera camera, GameRenderer gameRenderer, LightmapTextureManager lightmap, Matrix4f proj, CallbackInfo ci) {
        ESP esp = ModuleManager.get(ESP.class);
        if (esp != null) esp.onRender3D(matrices);

        Tracers tracers = ModuleManager.get(Tracers.class);
        if (tracers != null) tracers.onRender3D(matrices);
    }
}
