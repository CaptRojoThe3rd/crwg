package com.captrojo.crwg.client.render.block;

import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.tileentity.TESnowedPlant;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;

public class RenderSnowedPlant implements ISimpleBlockRenderingHandler {
	private final RenderDoublePlant double_plant_renderer;

	public RenderSnowedPlant(RenderDoublePlant renderer) {
		this.double_plant_renderer = renderer;
	}

	@Override
	public void renderInventoryBlock(Block block, int meta, int model_id, RenderBlocks rb) {
	}

	@Override
	public boolean renderWorldBlock(
		IBlockAccess world, int x, int y, int z, Block block, int model_id, RenderBlocks rb
	) {
		/* Who says I can't reference a tile entity in a regular block renderer? */
		TileEntity te0 = world.getTileEntity(x, y, z);
		if (!(te0 instanceof TESnowedPlant te)) {
			return false;
		}

		if (te.plant_block == Blocks.double_plant) {
			this.double_plant_renderer.renderWorldBlock(world, x, y, z, te.plant_block, 40, rb);
		} else {
			rb.renderBlockByRenderType(te.plant_block, x, y, z);
		}
		if (te.snow_layers > 0) {
			rb.setRenderBounds(0.0, 0.0, 0.0, 1.0, (double) te.snow_layers / 8.0, 1.0);
			rb.renderStandardBlock(ModBlocks.snowed_plant, x, y, z);
		}

		return true;
	}

	@Override
	public boolean shouldRender3DInInventory(int model_id) {
		return false;
	}

	@Override
	public int getRenderId() {
		return BlockRenderIDs.SNOWED_PLANT.id;
	}
}
