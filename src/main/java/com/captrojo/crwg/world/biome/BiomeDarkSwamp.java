package com.captrojo.crwg.world.biome;

import java.util.Random;

import com.captrojo.crwg.event.VillageBlockPaletteEvent;
import com.captrojo.crwg.util.block.BlockMetas;
import com.captrojo.crwg.util.position.BlockPos;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.GenWorld;
import com.captrojo.crwg.world.gen.feature.Feature;
import com.captrojo.crwg.world.gen.feature.FeatureGens;
import com.captrojo.crwg.world.gen.feature.tree.TreeGens;

import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BiomeDarkSwamp extends BiomeAbstractSwamp {
	public BiomeDarkSwamp(final BiomeInfo info, final float temperature, final float rainfall) {
		super(info, temperature, rainfall);

		this.spawnableMonsterList.add(new BiomeGenBase.SpawnListEntry(EntitySlime.class, 1, 1, 1));

		this.flowers.clear();
		this.addFlower(Blocks.red_flower, 1, 10);
	}

	@Override
	public Feature getTreeGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return TreeGens.oak_swamp;
	}

	@Override
	public Feature getFlowerGen(final GenWorld gw, final Random rand, final BlockPos pos) {
		return FeatureGens.flower_blue_orchid;
	}

	@Override
	public void modifyVillageBlockPalette(final VillageBlockPaletteEvent event) {
		if (event.original_block == Blocks.log) {
			event.changeLogBlock(BlockMetas.dark_oak_log);
		} else if (event.original_block == Blocks.planks) {
			event.changeBlock(BlockMetas.dark_oak_planks);
		} else if (event.original_block == Blocks.oak_stairs) {
			event.changeBlock(Blocks.dark_oak_stairs);
		} else {
			super.modifyVillageBlockPalette(event);
		}
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeGrassColor(final int x, final int y, final int z) {
		double d0 = BiomeGenBase.plantNoise.func_151601_a((double) x * 0.0225, (double) z * 0.0225);
		return (d0 < -0.1) ? 0x4c763c : 0x6a7039;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public int getBiomeFoliageColor(final int x, final int y, final int z) {
		return 0x6a7039;
	}
}
