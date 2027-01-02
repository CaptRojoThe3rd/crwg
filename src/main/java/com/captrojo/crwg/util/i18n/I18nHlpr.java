package com.captrojo.crwg.util.i18n;

import java.util.List;

import com.captrojo.crwg.main.CRWG;

import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;

public abstract class I18nHlpr {
	public static void addItemDesc(ItemStack stack, List<String> list) {
		String key = stack.getUnlocalizedName() + ".desc";
		String val = I18nHlpr.get(key);

		if (key.equals(val)) {
			return;
		}

		String[] lines = val.split("\\\\n"); /* thanks, Java */
		for (String str : lines) {
			list.add(str);
		}
	}

	public static String get(String key) {
		return INSTANCE.getI(key);
	}

	public static String getf(String key, Object... data) {
		return INSTANCE.getfI(key, data);
	}

	public static ChatComponentTranslation chat(String key) {
		return INSTANCE.chatI(key);
	}

	public static ChatComponentTranslation chatf(String key, Object... data) {
		return INSTANCE.chatfI(key, data);
	}

	private static final I18nHlpr INSTANCE = CRWG.proxy.getI18nHlpr();

	protected abstract String getI(String key);

	protected abstract String getfI(String key, Object... data);

	protected abstract ChatComponentTranslation chatI(String key);

	protected abstract ChatComponentTranslation chatfI(String key, Object... data);
}
