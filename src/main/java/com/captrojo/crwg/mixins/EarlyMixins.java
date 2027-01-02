package com.captrojo.crwg.mixins;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Nonnull;

import org.spongepowered.asm.mixin.MixinEnvironment;

import com.gtnewhorizon.gtnhmixins.IEarlyMixinLoader;

import cpw.mods.fml.relauncher.IFMLLoadingPlugin;

@IFMLLoadingPlugin.MCVersion("1.7.10")
public class EarlyMixins extends ConfigurableMixins implements IFMLLoadingPlugin, IEarlyMixinLoader {
	private static final MixinEnvironment.Side SIDE = MixinEnvironment.getCurrentEnvironment().getSide();

	@Override
	public String[] getASMTransformerClass() {
		return null;
	}

	@Override
	public String getModContainerClass() {
		return null;
	}

	@Override
	public String getSetupClass() {
		return null;
	}

	@Override
	public void injectData(Map<String, Object> data) {
	}

	@Override
	public String getAccessTransformerClass() {
		return null;
	}

	@Override
	public String getMixinConfig() {
		return "mixins.crwg.early.json";
	}

	@Override
	public @Nonnull List<String> getMixins(Set<String> loaded_core_mods) {
		this.loadConfig("early_mixins");
		final List<String> mixins = new ArrayList<>();

		this.addMixin(mixins, "common.BlockCauldronMixin");
		this.addMixin(mixins, "common.BlockCropsMixin");
		this.addMixin(mixins, "common.BlockDeadBushMixin");
		this.addMixin(mixins, "common.BlockReedMixin");
		this.addMixin(mixins, "common.BlockStemMixin");

		/* Why doesn't EndlessIDs fix this?! That's your job, EndlessIDs! */
		this.addMixin(mixins, "common.CommandSetBlockMixin");

		this.addMixin(mixins, "common.ItemSnowMixin");

		this.addMixin(mixins, "common.MapGenScatteredFeatureMixin");
		this.addMixin(mixins, "common.MapGenScatteredFeatureStartMixin");

		this.addMixin(mixins, "common.StructureVillagePiecesVillageMixin");

		this.addMixin(mixins, "common.ChunkMixin");
		this.addMixin(mixins, "common.WorldMixin");
		this.addMixin(mixins, "common.WorldProviderMixin");

		this.addMixin(mixins, "common.joke.MapGenVillageMixin");

		if (SIDE == MixinEnvironment.Side.CLIENT) {
			this.addMixin(mixins, "client.BlockLiquidMixin");
			this.addMixin(mixins, "client.BlockMyceliumMixin");
			this.addMixin(mixins, "client.ItemBlockMixin");
		}

		this.saveConfig();
		return mixins;
	}
}
