package com.captrojo.crwg.world;

import com.cardinalstar.cubicchunks.api.IntRange;
import com.cardinalstar.cubicchunks.api.world.ICubicWorldType;
import com.cardinalstar.cubicchunks.api.worldgen.IWorldGenerator;

import com.captrojo.crwg.client.gui.GuiCustomizeCRWGWorld;
import com.captrojo.crwg.util.YVals;
import com.captrojo.crwg.world.cubic.CubicWorldGenerator;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.IChunkProvider;

import cpw.mods.fml.common.Optional;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@Optional.Interface(
	iface = "com.cardinalstar.cubicchunks.api.world.ICubicWorldType", modid = "cubicchunks"
)
public class WorldTypeCRWG extends WorldType implements ICubicWorldType {
	public WorldTypeCRWG(final String name) {
		super(name);
	}

	@Override
	public IChunkProvider getChunkGenerator(final World world, final String gen_optns) {
		return new ChunkProviderCRWG(
			world, world.getSeed(), world.getWorldInfo().isMapFeaturesEnabled(), gen_optns
		);
	}

	@Override
	public WorldChunkManager getChunkManager(World world) {
		return new WorldChunkManagerCRWG();
	}

	@Override
	public float getCloudHeight() {
		return (float) (YVals.SEA_LVL_Y + 224);
	}

	@Override
	public boolean isCustomizable() {
		return true;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public void onCustomizeButton(final Minecraft mc, final GuiCreateWorld gui_create_world) {
		mc.displayGuiScreen(new GuiCustomizeCRWGWorld(gui_create_world));
	}

	@Optional.Method(modid = "cubicchunks")
	@Override
	public IWorldGenerator createCubeGenerator(final WorldServer world, final IChunkProvider chunk_gen) {
		return new CubicWorldGenerator(world, (ChunkProviderCRWG) chunk_gen);
	}

	@Optional.Method(modid = "cubicchunks")
	@Override
	public IntRange getGenerationRange(final World world) {
		return new IntRange(YVals.MIN_Y_LVL, YVals.MAX_Y_LVL + 1);
	}

	@Optional.Method(modid = "cubicchunks")
	@Override
	public boolean hasCubicGeneratorForWorld(final World world) {
		return (world.provider.dimensionId == 0);
	}
}
