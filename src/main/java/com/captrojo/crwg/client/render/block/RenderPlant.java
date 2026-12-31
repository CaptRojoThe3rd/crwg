package com.captrojo.crwg.client.render.block;

import com.captrojo.crwg.block.BlockPlant;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderPlant implements ISimpleBlockRenderingHandler {
	@Override
	public void renderInventoryBlock(
		final Block block, final int meta, final int model_id, final RenderBlocks rb
	) {
	}

	@Override
	public boolean renderWorldBlock(
		final IBlockAccess world,
		final int x, final int y, final int z,
		final Block block,
		final int model_id,
		final RenderBlocks rb
	) {
		BlockPlant plant = (BlockPlant) block;

		Tessellator ts = Tessellator.instance;
		ts.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		int color = block.colorMultiplier(world, x, y, z);
		float red = (float) (color >> 16 & 255) / 255.0F;
		float green = (float) (color >> 8 & 255) / 255.0F;
		float blue = (float) (color & 255) / 255.0F;

		if (EntityRenderer.anaglyphEnable) {
			float red2 = (red * 30.0F + green * 59.0F + blue * 11.0F) / 100.0F;
			float green2 = (red * 30.0F + green * 70.0F) / 100.0F;
			float blue2 = (red * 30.0F + blue * 70.0F) / 100.0F;
			red = red2;
			green = green2;
			blue = blue2;
		}

		ts.setColorOpaque_F(red, green, blue);
		double dx = (double) x;
		double dy = (double) y;
		double dz = (double) z;

		long rng;
		rng = (long) (x * 3129871) ^ (long) z * 116129781L ^ (long) y;
		rng = rng * rng * 42317861L + rng * 11L;

		int offs_type = plant.getRenderOffsetType();

		if (offs_type == 2) {
			dx += ((double) ((float) (rng >> 16 & 15L) / 15.0F) - 0.5) * 0.5;
			dy += ((double) ((float) (rng >> 20 & 15L) / 15.0F) - 1.0) * 0.2;
			dz += ((double) ((float) (rng >> 24 & 15L) / 15.0F) - 0.5) * 0.5;
		} else if (offs_type == 1) {
			dx += ((double) ((float) (rng >> 16 & 15L) / 15.0F) - 0.5) * 0.3;
			dz += ((double) ((float) (rng >> 24 & 15L) / 15.0F) - 0.5) * 0.3;
		}

		IIcon icon = block.getIcon(world, x, y, z, 0);
		rb.drawCrossedSquares(icon, dx, dy, dz, 1.0F);

		return true;
	}

	@Override
	public boolean shouldRender3DInInventory(final int model_id) {
		return false;
	}

	@Override
	public int getRenderId() {
		return BlockRenderIDs.PLANT.id;
	}
}
