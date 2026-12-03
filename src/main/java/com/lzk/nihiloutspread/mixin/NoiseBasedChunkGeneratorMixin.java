package com.lzk.nihiloutspread.mixin;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.lzk.nihiloutspread.init.ModBlocks;

@Mixin(NoiseBasedChunkGenerator.class)
public class NoiseBasedChunkGeneratorMixin {

    @Inject(method = "createFluidPicker", at = @At("HEAD"), cancellable = true)
    private static void createFluidPicker(NoiseGeneratorSettings settings,
            CallbackInfoReturnable<Aquifer.FluidPicker> cir) {
        boolean isOurDimension = settings.defaultBlock().is(ModBlocks.NILIGHT.get());

        if (!isOurDimension) {
            return;
        }

        int nexusLevel = -176;
        BlockState nexusBlock = ModBlocks.NEXUS.get().defaultBlockState();
        Aquifer.FluidStatus nexusStatus = new Aquifer.FluidStatus(nexusLevel, nexusBlock);

        int seaLevel = settings.seaLevel();
        Aquifer.FluidStatus waterStatus = new Aquifer.FluidStatus(seaLevel, settings.defaultFluid());

        cir.setReturnValue((x, y, z) -> y < Math.min(nexusLevel, seaLevel) ? nexusStatus : waterStatus);
    }
}