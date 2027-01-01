package com.captrojo.crwg.world.biome;

import com.captrojo.crwg.util.block.IBlockMeta;
import com.captrojo.crwg.world.biome.decoration.DecoratorOptions;
import com.captrojo.crwg.world.biome.info.BiomeInfo;
import com.captrojo.crwg.world.gen.data.GenPillarData;

import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeMushroomField extends CRWGBiome {
	private final byte mushrooms;

	public BiomeMushroomField(BiomeInfo info, float temperature, float rainfall, int mushrooms) {
		super(info, temperature, rainfall);

		this.mushrooms = (byte) mushrooms;

		this.spawnableMonsterList.clear();
		this.spawnableCreatureList.clear();
		this.spawnableWaterCreatureList.clear();

		this.spawnableCreatureList.add(new BiomeGenBase.SpawnListEntry(EntityMooshroom.class, 8, 4, 8));
	}

	@Override
	protected void initDecorators(long world_seed) {
		DecoratorOptions optns = new DecoratorOptions();

		optns.big_mushrooms = this.mushrooms;
		optns.mushrooms = this.mushrooms;

		this.decorator.setAllOptions(optns);
	}

	@Override
	public IBlockMeta getTopBlock(GenPillarData pdata) {
		return pdata.soil_type().mycelium();
	}
}
