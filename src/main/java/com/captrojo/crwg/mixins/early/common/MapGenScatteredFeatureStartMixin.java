package com.captrojo.crwg.mixins.early.common;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import com.captrojo.crwg.world.biome.CRWGBiome;
import com.captrojo.crwg.world.biome.data.ScatteredFeatures;

import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;

@Mixin(MapGenScatteredFeature.Start.class)
public abstract class MapGenScatteredFeatureStartMixin {
	@Inject(
		method = "<init>(Lnet/minecraft/world/World;Ljava/util/Random;II)V",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/world/World;getBiomeGenForCoords(II)Lnet/minecraft/world/biome/BiomeGenBase;"
		),
		locals = LocalCapture.CAPTURE_FAILHARD
	)
	private void translateCRWGBiomes(
		final World world, final Random rand, final int x, final int z,
		final CallbackInfo ci,
		BiomeGenBase biomegenbase
	) {
		if (biomegenbase instanceof CRWGBiome crwgbiome) {
			ScatteredFeatures feature = crwgbiome.getScatteredFeature();
			if (feature == null) {
				return;
			}
			switch (feature) {
			case DESERT_PYRAMID:
				biomegenbase = BiomeGenBase.desert;
				break;
			case JUNGLE_TEMPLE:
				biomegenbase = BiomeGenBase.jungle;
				break;
			case WITCH_HUT:
				biomegenbase = BiomeGenBase.swampland;
				break;
			}
		}
	}
}
