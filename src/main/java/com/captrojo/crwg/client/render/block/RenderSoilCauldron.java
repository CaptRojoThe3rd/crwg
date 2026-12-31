package com.captrojo.crwg.client.render.block;

import com.captrojo.crwg.block.BlockSoilCauldron;
import com.captrojo.crwg.block.ModBlocks;
import com.captrojo.crwg.world.biome.data.SoilType;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCauldron;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;

public class RenderSoilCauldron implements ISimpleBlockRenderingHandler {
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
		final double dx = (double) x;
		final double dy = (double) y;
		final double dz = (double) z;

		rb.renderStandardBlock(block, x, y, z);
		Tessellator ts = Tessellator.instance;
		ts.setBrightness(block.getMixedBrightnessForBlock(world, x, y, z));
		int l = block.colorMultiplier(world, x, y, z);
		float r = (float) (l >> 16 & 0xff) / 255.0F;
		float g = (float) (l >> 8 & 0xff) / 255.0F;
		float b = (float) (l & 0xff) / 255.0F;

		if (EntityRenderer.anaglyphEnable) {
			float ra = (r * 30.0F + g * 59.0F + b * 11.0F) / 100.0F;
			float ga = (r * 30.0F + g * 70.0F) / 100.0F;
			float ba = (r * 30.0F + b * 70.0F) / 100.0F;
			r = ra;
			g = ga;
			b = ba;
		}

		ts.setColorOpaque_F(r, g, b);
		IIcon icon = block.getBlockTextureFromSide(2);

		final double d = 0.125;
		rb.renderFaceXPos(block, dx - 1.0 + d, dy, dz, icon);
		rb.renderFaceXNeg(block, dx + 1.0 - d, dy, dz, icon);
		rb.renderFaceZPos(block, dx, dy, (double) dz - 1.0 + d, icon);
		rb.renderFaceZNeg(block, dx, dy, (double) dz + 1.0 - d, icon);
		icon = BlockCauldron.getCauldronIcon("inner");
		rb.renderFaceYPos(block, dx, (double) ((float) y - 1.0F + 0.25F), (double) z, icon);
		rb.renderFaceYNeg(block, dx, (double) ((float) y + 1.0F - 0.75F), (double) z, icon);
		int meta = world.getBlockMetadata(x, y, z);

		if (BlockSoilCauldron.hasSoil(meta)) {
			SoilType st = BlockSoilCauldron.getSoilType(meta);
			icon = st.dirt().block().getIcon(0, 0);
			rb.renderFaceYPos(block, dx, dy - 0.2, dz, icon);
		}
		if (BlockSoilCauldron.hasWater(meta)) {
			icon = ModBlocks.soil_cauldron.icon_processing;
			rb.renderFaceYPos(block, dx, dy - 0.15, dz, icon);
		}
		if (BlockSoilCauldron.hasProcCompleted(meta)) {
			icon = ModBlocks.soil_cauldron.icon_completed;
			rb.renderFaceYPos(block, dx, dy - 0.2, dz, icon);
		}

		return true;
	}

	@Override
	public boolean shouldRender3DInInventory(int model_id) {
		return false;
	}

	@Override
	public int getRenderId() {
		return BlockRenderIDs.SOIL_CAULDRON.id;
	}
}
