package com.captrojo.crwg.client.render.tileentity;

import com.captrojo.crwg.tileentity.TESignCRWG;

import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ResourceLocation;

public class RenderTESignCRWG extends TileEntitySignRenderer {
	@Override
	protected void bindTexture(final ResourceLocation resource) {
	}

	@Override
	public void renderTileEntityAt(
		final TileEntitySign sign,
		final double x, final double y, final double z,
		final float fticks
	) {
		if (sign instanceof TESignCRWG sign_crwg) {
			super.bindTexture(sign_crwg.sign.resource);
		} else {
			super.bindTexture(TileEntitySignRenderer.field_147513_b);
		}
		super.renderTileEntityAt(sign, x, y, z, fticks);
	}
}
