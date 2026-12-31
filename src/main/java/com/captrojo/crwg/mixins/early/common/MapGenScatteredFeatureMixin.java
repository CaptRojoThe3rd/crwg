package com.captrojo.crwg.mixins.early.common;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.captrojo.crwg.world.biome.CRWGBiome;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;

@Mixin(MapGenScatteredFeature.class)
public abstract class MapGenScatteredFeatureMixin {
	@Inject(
		method = "canSpawnStructureAtCoords(II)Z",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/world/biome/WorldChunkManager;getBiomeGenAt(II)Lnet/minecraft/world/biome/BiomeGenBase;"
		),
		locals = LocalCapture.CAPTURE_FAILHARD,
		cancellable = true
	)
	private void canSpawnStructureAtCoords_allowCRWGBiomes(
		final int x, final int z,
		final CallbackInfoReturnable<Boolean> cir,
		int k, int l, int i1, int j1, Random random, BiomeGenBase biomegenbase
	) {
		if (biomegenbase instanceof CRWGBiome crwgbiome && crwgbiome.getScatteredFeature() != null) {
			cir.setReturnValue(true);
			cir.cancel();
		}
	}
}
