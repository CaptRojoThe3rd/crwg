package com.captrojo.crwg.client.render.block;

import com.captrojo.crwg.block.BlockGrassCRWG;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.world.IBlockAccess;

public class RenderGrassCRWG implements ISimpleBlockRenderingHandler {
	@Override
	public void renderInventoryBlock(
		final Block block, final int meta, final int model_id, final RenderBlocks rb
	) {
		if (!(block instanceof BlockGrassCRWG grass)) {
			return;
		}
		final double INSET = 0.00001;
		rb.overrideBlockBounds(INSET, INSET, INSET, 1.0 - INSET, 1.0 - INSET, 1.0 - INSET);
		rb.renderBlockAsItem(grass.renderHackInner(), 0, 1.0F);
		rb.unlockBlockBounds();
		rb.renderBlockAsItem(grass.renderHackOuter(), 0, 1.0F);
	}

	@Override
	public boolean renderWorldBlock(
		final IBlockAccess world,
		final int x, final int y, final int z,
		final Block block,
		final int model_id,
		final RenderBlocks rb
	) {
		if (!(block instanceof BlockGrassCRWG grass)) {
			return false;
		}
		rb.renderStandardBlock(grass.renderHackInner(), x, y, z);
		rb.renderStandardBlock(grass.renderHackOuter(), x, y, z);
		return true;
	}

	@Override
	public boolean shouldRender3DInInventory(final int model_id) {
		return true;
	}

	@Override
	public int getRenderId() {
		return BlockRenderIDs.GRASS_BLOCK.id;
	}
}
