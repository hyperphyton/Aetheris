package dev.aetheris.mixin;

import dev.aetheris.module.Module;
import dev.aetheris.module.ModuleManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Arrays;
import java.util.List;

@Mixin(targets = "net.minecraft.client.render.block.BlockOcclusionCache")
public class BlockOcclusionCacheMixin {
    private static final List<Block> XRAY_ORES = Arrays.asList(
        Blocks.DIAMOND_ORE, Blocks.GOLD_ORE, Blocks.IRON_ORE, Blocks.EMERALD_ORE,
        Blocks.ANCIENT_DEBRIS, Blocks.NETHER_GOLD_ORE, Blocks.CHEST, Blocks.ENDER_CHEST
    );

    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private void onShouldDrawSide(BlockState state, BlockView view, BlockPos pos, Direction facing, CallbackInfoReturnable<Boolean> cir) {
        Module xray = ModuleManager.getByName("XRay");
        if (xray != null && xray.isEnabled()) {
            cir.setReturnValue(XRAY_ORES.contains(state.getBlock()));
        }
    }
}
