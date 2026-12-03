package com.lzk.nihiloutspread.nihil.mantle;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber
public class NihilMantleServer {

	private static final int SYNC_INTERVAL = 100;
	private static final int DIRTY_INTERVAL = 200;

	private static int syncCooldown = 0;
	private static int dirtyCooldown = 0;

	@SubscribeEvent
	public static void onServerTick(ServerTickEvent.Post event) {
		MinecraftServer server = event.getServer();
		NihilMantleData data = NihilMantleData.get(server);

		data.tickPassive();

		if (++dirtyCooldown >= DIRTY_INTERVAL) {
			dirtyCooldown = 0;
			data.setDirty();
		}

		if (++syncCooldown >= SYNC_INTERVAL) {
			syncCooldown = 0;
			NihilMantleNetwork.broadcast(data.getLocalTime());
		}
	}

	@SubscribeEvent
	public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer player))
			return;
		MinecraftServer server = player.getServer();
		if (server == null)
			return;

		NihilMantleData data = NihilMantleData.get(server);
		NihilMantleNetwork.sendTo(player, data.getLocalTime(), true);
	}

	@SubscribeEvent
	public static void onRegisterCommands(RegisterCommandsEvent event) {
		NihilMantleCommand.register(event.getDispatcher());
	}
}