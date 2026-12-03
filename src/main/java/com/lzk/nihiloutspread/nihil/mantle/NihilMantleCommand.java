package com.lzk.nihiloutspread.nihil.mantle;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class NihilMantleCommand {

	private NihilMantleCommand() {
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("mantle")
				.requires(src -> src.hasPermission(2))
				.then(Commands.literal("set")
						.then(mantleArg(NihilMantle.BLUE_MOON))
						.then(mantleArg(NihilMantle.RED_MOON))
						.then(mantleArg(NihilMantle.ECLIPSE))
						.then(Commands.argument("ticks", IntegerArgumentType.integer(0))
								.executes(ctx -> setTicks(ctx.getSource(),
										IntegerArgumentType.getInteger(ctx, "ticks")))))
				.then(Commands.literal("add")
						.then(Commands.argument("ticks", IntegerArgumentType.integer())
								.executes(ctx -> addTicks(ctx.getSource(),
										IntegerArgumentType.getInteger(ctx, "ticks")))))
				.then(Commands.literal("get")
						.executes(ctx -> get(ctx.getSource()))));
	}

	private static com.mojang.brigadier.builder.LiteralArgumentBuilder<CommandSourceStack> mantleArg(
			NihilMantle mantle) {
		return Commands.literal(mantle.getLiteral())
				.executes(ctx -> setTicks(ctx.getSource(),
						NihilMantleCycle.middleOf(mantle)));
	}

	private static int setTicks(CommandSourceStack src, int ticks) {
		NihilMantleData data = NihilMantleData.get(src.getServer());
		data.setLocalTime(ticks);
		NihilMantleNetwork.broadcast(data.getLocalTime());

		NihilMantle mantle = NihilMantleCycle.weightsAt(data.getLocalTime()).dominant();
		src.sendSuccess(() -> Component.literal("Mantle cycle set to ")
				.append(mantle.getDisplayName())
				.append(" (" + data.getLocalTime() + " ticks)"), true);
		return 1;
	}

	private static int addTicks(CommandSourceStack src, int ticks) {
		NihilMantleData data = NihilMantleData.get(src.getServer());
		data.advance(ticks);
		NihilMantleNetwork.broadcast(data.getLocalTime());

		NihilMantle mantle = NihilMantleCycle.weightsAt(data.getLocalTime()).dominant();
		src.sendSuccess(() -> Component.literal("Mantle cycle advanced to ")
				.append(mantle.getDisplayName())
				.append(" (" + data.getLocalTime() + " ticks)"), true);
		return 1;
	}

	private static int get(CommandSourceStack src) {
		NihilMantleData data = NihilMantleData.get(src.getServer());
		NihilMantle mantle = NihilMantleCycle.weightsAt(data.getLocalTime()).dominant();

		src.sendSuccess(() -> Component.literal("Current mantle: ")
				.append(mantle.getDisplayName())
				.append(" (" + data.getLocalTime() + " / "
						+ NihilMantleCycle.TOTAL_CYCLE + " ticks)"),
				false);
		return 1;
	}
}