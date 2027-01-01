package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.captrojo.crwg.world.biome.CRWGBiome;
import com.captrojo.crwg.world.biome.data.ScatteredFeatures;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;

@Mixin(MapGenScatteredFeature.Start.class)
public abstract class MapGenScatteredFeatureStartMixin {
	@ModifyVariable(
		method = "<init>(Lnet/minecraft/world/World;Ljava/util/Random;II)V",
		at = @At(
			value = "INVOKE_ASSIGN",
			target = "Lnet/minecraft/world/World;getBiomeGenForCoords(II)Lnet/minecraft/world/biome/BiomeGenBase;"
		),
		ordinal = 0
	)
	private BiomeGenBase translateCRWGBiomes(final BiomeGenBase biome) {
		if (biome instanceof CRWGBiome crwgbiome) {
			ScatteredFeatures feature = crwgbiome.getScatteredFeature();
			if (feature == null) {
				return biome;
			}
			switch (feature) {
			case DESERT_PYRAMID:
				return BiomeGenBase.desert;
			case JUNGLE_TEMPLE:
				return BiomeGenBase.jungle;
			case WITCH_HUT:
				return BiomeGenBase.swampland;
			}
		}
		return biome;
	}
}
