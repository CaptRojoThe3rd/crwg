package com.captrojo.crwg.world.biome.decoration.decors;

import java.util.Random;

import com.captrojo.crwg.util.func.TriArgFloatProvider;
import com.captrojo.crwg.util.func.TriArgIntProvider;
import com.captrojo.crwg.world.biome.decoration.util.DecoCoords;
import com.captrojo.crwg.world.gen.placement.HeightProvider;

import com.gtnewhorizon.gtnhlib.blockpos.BlockPos;

import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class OreDecoration extends Decoration
{
	private final WorldGenerator gen;
	private final HeightProvider height_prov;
	private final TriArgIntProvider<World, Random, DecoCoords> count;
	private final TriArgFloatProvider<World, Random, DecoCoords> chance;

	public OreDecoration(
		final Enum<?> event_type,
		final String event_desc,
		final WorldGenerator gen,
		final HeightProvider height_prov,
		final TriArgIntProvider<World, Random, DecoCoords> count,
		final TriArgFloatProvider<World, Random, DecoCoords> chance
	) {
		super(event_type, event_desc);
		this.gen = gen;
		this.height_prov = height_prov;
		this.count = count;
		this.chance = chance;
	}

	@Override
	public void decorate(final World world, final Random rand, final DecoCoords dpos)
	{
		final BlockPos pos = new BlockPos();
		final int count = this.count.getInt(world, rand, dpos);
		final float chance = this.chance.getFloat(world, rand, dpos);
		for (int c = 0; c < count; c++) {
			if (chance < 1.0F && rand.nextFloat() > chance) {
				continue;
			}
			dpos.applyRandPos(pos);
			pos.y = this.height_prov.getHeight(rand);
			this.gen.generate(world, rand, pos.x, pos.y, pos.z);
		}
	}

	@Override
	protected WorldGenerator getConstantGenerator()
	{
		return this.gen;
	}
}
