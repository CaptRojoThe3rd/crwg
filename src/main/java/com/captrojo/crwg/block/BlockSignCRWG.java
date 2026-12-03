package com.captrojo.crwg.block;

import java.util.Random;

import com.captrojo.crwg.main.CRWG;
import com.captrojo.crwg.tileentity.TESignCRWG;
import com.captrojo.crwg.tileentity.TESignCRWG.Sign;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSign;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class BlockSignCRWG extends BlockSign {
	private final Sign sign;
	private String item_texture_name;
	private Block standing_sign;

	private BlockSignCRWG(final String name, final Sign sign, final boolean standing) {
		super(TESignCRWG.class, true);
		this.sign = sign;
		this.setBlockName(name);
	}

	public BlockSignCRWG(final String name, final Sign sign, final String item_name) {
		this(name, sign, true);
		this.item_texture_name = CRWG.ident("wood/" + item_name);
	}

	public BlockSignCRWG(final String name, final Sign sign, final Block standing_sign) {
		this(name, sign, false);
		this.standing_sign = standing_sign;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public String getItemIconName() {
		return this.item_texture_name;
	}

	@Override
	@SideOnly(Side.CLIENT)
	public Item getItem(final World world, final int x, final int y, final int z) {
		if (this.standing_sign == null) {
			return Item.getItemFromBlock(this);
		}
		return Item.getItemFromBlock(this.standing_sign);
	}

	@Override
	public Item getItemDropped(final int meta, final Random rand, final int fortune) {
		if (this.standing_sign == null) {
			return Item.getItemFromBlock(this);
		}
		return Item.getItemFromBlock(this.standing_sign);
	}

	@Override
	public TileEntity createNewTileEntity(final World world, final int meta) {
		return new TESignCRWG(this.sign);
	}
}
