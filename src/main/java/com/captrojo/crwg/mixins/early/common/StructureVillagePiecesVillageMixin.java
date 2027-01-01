package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.world.biome.ModBiomes;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;

import net.minecraftforge.common.MinecraftForge;

import cpw.mods.fml.common.eventhandler.Event.Result;

@Mixin(StructureVillagePieces.Village.class)
public abstract class StructureVillagePiecesVillageMixin extends StructureComponent {
	@Inject(
		method = "placeBlockAtCurrentPosition(Lnet/minecraft/world/World;Lnet/minecraft/block/Block;IIIILnet/minecraft/world/gen/structure/StructureBoundingBox;)V",
		at = @At(value = "HEAD"),
		cancellable = true
	)
	private void placeBlockAtCurrentPosition_paletteEvent(
		World world, Block block, int meta, int x, int y, int z, StructureBoundingBox sbb,
		CallbackInfo ci
	) {
		StructureVillagePieces.Village self = (StructureVillagePieces.Village) (Object) this;
		BiomeGenBase biome;
		if (self.startPiece == null || self.startPiece.biome == null) {
			biome = ModBiomes.grassland;
		} else {
			biome = self.startPiece.biome;
		}
		VillageBlockPaletteEvent event = new VillageBlockPaletteEvent(
			world, biome, block, meta, x, y, z, false
		);
		MinecraftForge.TERRAIN_GEN_BUS.post(event);
		if (event.getResult() == Result.DENY) {
			super.placeBlockAtCurrentPosition(world, event.new_block, event.new_meta, x, y, z, sbb);
			ci.cancel();
		}
	}

	@Inject(
		method = "fillWithBlocks(Lnet/minecraft/world/World;Lnet/minecraft/world/gen/structure/StructureBoundingBox;IIIIIILnet/minecraft/block/Block;Lnet/minecraft/block/Block;Z)V",
		at = @At(value = "HEAD"),
		cancellable = true
	)
	private void fillWithBlocks_paletteEvent(
		World world,
		StructureBoundingBox sbb,
		int x1, int y1, int z1,
		int x2, int y2, int z2,
		Block block,
		Block replace_block,
		boolean always_replace /* I'm not sure this does what it says it does... */,

		CallbackInfo ci
	) {
		StructureVillagePieces.Village self = (StructureVillagePieces.Village) (Object) this;
		BiomeGenBase biome;
		if (self.startPiece == null || self.startPiece.biome == null) {
			biome = ModBiomes.grassland;
		} else {
			biome = self.startPiece.biome;
		}
		VillageBlockPaletteEvent event = new VillageBlockPaletteEvent(
			world, biome, block, replace_block, x1, y1, z1, x2, y2, z2
		);
		MinecraftForge.TERRAIN_GEN_BUS.post(event);
		if (event.getResult() == Result.DENY) {
			super.fillWithMetadataBlocks(
				world,
				sbb,
				x1, y1, z1,
				x2, y2, z2,
				event.new_block,
				event.new_meta,
				event.new_replace_block,
				event.new_replace_meta,
				always_replace
			);
			ci.cancel();
		}
	}

	@Inject(
		method = "func_151554_b(Lnet/minecraft/world/World;Lnet/minecraft/block/Block;IIIILnet/minecraft/world/gen/structure/StructureBoundingBox;)V",
		at = @At(value = "HEAD"),
		cancellable = true
	)
	private void func_151554_b_paletteEvent(
		World world, Block block, int meta, int x, int y, int z, StructureBoundingBox sbb,
		CallbackInfo ci
	) {
		StructureVillagePieces.Village self = (StructureVillagePieces.Village) (Object) this;
		BiomeGenBase biome;
		if (self.startPiece == null || self.startPiece.biome == null) {
			biome = ModBiomes.grassland;
		} else {
			biome = self.startPiece.biome;
		}
		VillageBlockPaletteEvent event = new VillageBlockPaletteEvent(
			world, biome, block, meta, x, y, z, true
		);
		MinecraftForge.TERRAIN_GEN_BUS.post(event);
		if (event.getResult() == Result.DENY) {
			super.func_151554_b(world, event.new_block, event.new_meta, x, y, z, sbb);
			ci.cancel();
		}
	}
}
