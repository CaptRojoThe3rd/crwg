package com.captrojo.crwg.client.gui;

import com.captrojo.crwg.util.I18nUtil;
import com.captrojo.crwg.world.biome.data.BiomeTypeCRWG;
import com.captrojo.crwg.world.biome.data.LandType;
import com.captrojo.crwg.world.customization.BiomeTypeMode;
import com.captrojo.crwg.world.customization.LandTypeMode;
import com.captrojo.crwg.world.customization.ModWorldCustomizationOptns;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiScreen;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class GuiCustomizeCRWGWorld extends GuiScreen {
	private final GuiCreateWorld parent_gui;
	private ModWorldCustomizationOptns options;

	private final String lbl_land_mode;
	private final String lbl_land_type;
	private final String lbl_biome_mode;
	private final String lbl_biome_type;
	private final String lbl_enable_caves;

	private GuiButton btn_land_mode;
	private GuiButton btn_land_type;
	private GuiButton btn_biome_mode;
	private GuiButton btn_biome_type;
	private GuiButton btn_enable_caves;

	public GuiCustomizeCRWGWorld(final GuiCreateWorld parent_gui) {
		this.parent_gui = parent_gui;
		if (parent_gui.field_146334_a == null || parent_gui.field_146334_a.equals("")) {
			this.options = new ModWorldCustomizationOptns();
		} else {
			this.options = ModWorldCustomizationOptns.fromString(parent_gui.field_146334_a);
		}
		this.lbl_land_mode = I18nUtil.get("gui.landTypeMode");
		this.lbl_land_type = I18nUtil.get("gui.landType");
		this.lbl_biome_mode = I18nUtil.get("gui.biomeTypeMode");
		this.lbl_biome_type = I18nUtil.get("gui.biomeType");
		this.lbl_enable_caves = I18nUtil.get("gui.enableCaves");
	}

	private void closeGui() {
		this.parent_gui.field_146334_a = this.options.toString();
		Minecraft.getMinecraft().displayGuiScreen(this.parent_gui);
	}

	private void updateButtons() {
		this.btn_land_mode.displayString = I18nUtil.get(this.options.land_mode.i18n_key);
		this.btn_land_type.enabled = this.options.land_mode == LandTypeMode.SINGLE;
		this.btn_land_type.displayString = this.options.land_type.getLocalizedName();
		this.btn_biome_mode.displayString = I18nUtil.get(this.options.biome_mode.i18n_key);
		this.btn_biome_type.enabled = this.options.biome_mode == BiomeTypeMode.SINGLE;
		this.btn_biome_type.displayString = this.options.biome_type.getLocalizedName();
		this.btn_enable_caves.displayString = I18nUtil.get(
			this.options.enable_caves ? "options.on" : "options.off"
		);
	}

	@Override
	public void drawScreen(final int mouse_x, final int mouse_y, final float partial_ticks) {
		this.drawDefaultBackground();
		super.drawScreen(mouse_x, mouse_y, partial_ticks);

		FontRenderer fr = this.fontRendererObj;
		fr.drawString(this.lbl_land_mode, this.width / 2 - 150, this.height / 2 - 96, 0xffffff);
		fr.drawString(this.lbl_land_type, this.width / 2 - 150, this.height / 2 - 71, 0xffffff);
		fr.drawString(this.lbl_biome_mode, this.width / 2 - 150, this.height / 2 - 46, 0xffffff);
		fr.drawString(this.lbl_biome_type, this.width / 2 - 150, this.height / 2 - 21, 0xffffff);
		fr.drawString(this.lbl_enable_caves, this.width / 2 - 150, this.height / 2 + 4, 0xffffff);
	}

	@Override
	protected void actionPerformed(final GuiButton button) {
		if (button.id == 0) {
			this.closeGui();
			return;
		} else if (button.id == 10) {
			this.options.land_mode = LandTypeMode.next(this.options.land_mode);
		} else if (button.id == 11) {
			this.options.land_type = LandType.next(this.options.land_type);
		} else if (button.id == 20) {
			this.options.biome_mode = BiomeTypeMode.next(this.options.biome_mode);
		} else if (button.id == 21) {
			this.options.biome_type = BiomeTypeCRWG.next(this.options.biome_type);
		} else if (button.id == 30) {
			this.options.enable_caves = !this.options.enable_caves;
		}
		this.updateButtons();
	}

	@Override
	public void initGui() {
		this.btn_land_mode = new GuiButton(10, this.width / 2 - 40, this.height / 2 - 100, 200, 20, "");
		this.btn_land_type = new GuiButton(11, this.width / 2 - 40, this.height / 2 - 75, 200, 20, "");
		this.btn_biome_mode = new GuiButton(20, this.width / 2 - 40, this.height / 2 - 50, 200, 20, "");
		this.btn_biome_type = new GuiButton(21, this.width / 2 - 40, this.height / 2 - 25, 200, 20, "");
		this.btn_enable_caves = new GuiButton(30, this.width / 2 - 40, this.height / 2, 200, 20, "");

		this.buttonList.add(
			new GuiButton(
				0, this.width / 2 - 50, this.height / 2 + 50, 100, 20, I18nUtil.get("gui.done")
			)
		);
		this.buttonList.add(this.btn_land_mode);
		this.buttonList.add(this.btn_land_type);
		this.buttonList.add(this.btn_biome_mode);
		this.buttonList.add(this.btn_biome_type);
		this.buttonList.add(this.btn_enable_caves);

		this.updateButtons();
	}
}
