package com.captrojo.crwg.client.render.block;

import com.captrojo.crwg.block.BlockDoublePlantCRWG;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;

public class RenderDoublePlant implements ISimpleBlockRenderingHandler {
	private void render(
		final IIcon icon,
		final int brightness,
		final int color,
		final double xd, final double yd, final double zd,
		final RenderBlocks rb
	) {
		Tessellator ts = Tessellator.instance;
		ts.setBrightness(brightness);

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
		rb.drawCrossedSquares(icon, xd, yd, zd, 1.0F);
	}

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
		BlockDoublePlant plant = (BlockDoublePlant) block;

		int brightness = block.getMixedBrightnessForBlock(world, x, y, z);

		long rng = (long) (x * 3129871) ^ (long) z * 116129781L;
		rng = rng * rng * 42317861L + rng * 11L;

		double xd = (double) x;
		double yd = (double) y;
		double zd = (double) z;
		xd += ((double) ((float) (rng >> 16 & 15L) / 15.0F) - 0.5) * 0.3;
		zd += ((double) ((float) (rng >> 24 & 15L) / 15.0F) - 0.5) * 0.3;

		int meta = 0;
		IIcon icon_1, icon_2 = null;
		if (block instanceof BlockDoublePlantCRWG plant_crwg) {
			icon_1 = plant_crwg.getIcon(world, x, y, z, 0, false);
			if (plant_crwg.non_colored_layer) {
				icon_2 = plant_crwg.getIcon(world, x, y, z, 0, true);
			}
		} else {
			meta = world.getBlockMetadata(x, y, z);
			icon_1 = plant.func_149888_a(BlockDoublePlant.func_149887_c(meta), meta & 7);
		}

		this.render(icon_1, brightness, block.colorMultiplier(world, x, y, z), xd, yd, zd, rb);
		if (icon_2 != null) {
			this.render(icon_2, brightness, 0xffffff, xd, yd, zd, rb);
		}

		if (block == Blocks.double_plant && BlockDoublePlant.func_149887_c(meta)) {
			int lower_meta = world.getBlockMetadata(x, y - 1, z);
			if (lower_meta == 0) {
				Tessellator ts = Tessellator.instance;
				IIcon icon = plant.sunflowerIcons[0];
				double r0 = Math.cos((double) rng * 0.8D) * Math.PI * 0.1D;
				double rc = Math.cos(r0);
				double rs = Math.sin(r0);
				double u_min = (double) icon.getMinU();
				double v_min = (double) icon.getMinV();
				double u_max = (double) icon.getMaxU();
				double v_max = (double) icon.getMaxV();
				double d11 = 0.5 + 0.3 * rc - 0.5 * rs;
				double d12 = 0.5 + 0.5 * rc + 0.3 * rs;
				double d13 = 0.5 + 0.3 * rc + 0.5 * rs;
				double d14 = 0.5 + -0.5 * rc + 0.3 * rs;
				double d15 = 0.5 + -0.05 * rc + 0.5 * rs;
				double d16 = 0.5 + -0.5 * rc + -0.05 * rs;
				double d17 = 0.5 + -0.05 * rc - 0.5 * rs;
				double d18 = 0.5 + 0.5 * rc + -0.05 * rs;
				ts.addVertexWithUV(xd + d15, yd + 1.0, zd + d16, u_min, v_max);
				ts.addVertexWithUV(xd + d17, yd + 1.0, zd + d18, u_max, v_max);
				ts.addVertexWithUV(xd + d11, yd + 0.0, zd + d12, u_max, v_min);
				ts.addVertexWithUV(xd + d13, yd + 0.0, zd + d14, u_min, v_min);
				icon = plant.sunflowerIcons[1];
				u_min = (double) icon.getMinU();
				v_min = (double) icon.getMinV();
				u_max = (double) icon.getMaxU();
				v_max = (double) icon.getMaxV();
				ts.addVertexWithUV(xd + d17, yd + 1.0, zd + d18, u_min, v_max);
				ts.addVertexWithUV(xd + d15, yd + 1.0, zd + d16, u_max, v_max);
				ts.addVertexWithUV(xd + d13, yd + 0.0, zd + d14, u_max, v_min);
				ts.addVertexWithUV(xd + d11, yd + 0.0, zd + d12, u_min, v_min);
			}
		}

		return true;
	}

	@Override
	public boolean shouldRender3DInInventory(final int model_id) {
		return false;
	}

	@Override
	public int getRenderId() {
		return BlockRenderIDs.DOUBLE_PLANT.id;
	}
}
