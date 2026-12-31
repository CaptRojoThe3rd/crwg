package com.captrojo.crwg.mixins.early.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import net.minecraft.command.server.CommandSetBlock;

@Mixin(CommandSetBlock.class)
public abstract class CommandSetBlockMixin {
	@ModifyConstant(
		method = "processCommand(Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;)V",
		constant = @Constant(intValue = 15)
	)
	private static int getMaxMeta(final int original) {
		return 65535;
	}
}
