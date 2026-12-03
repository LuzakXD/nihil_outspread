package com.lzk.nihiloutspread.nihil.mantle;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(Dist.CLIENT)
public class NihilMantleClient {

	private static final int MAX_DRIFT = 40;

	private static int localTime = 0;
	private static int authoritativeTime = 0;

	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null || mc.isPaused())
			return;
		localTime = (localTime + 1) % NihilMantleCycle.TOTAL_CYCLE;
	}

	@SubscribeEvent
	public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
		reset();
	}

	public static void reset() {
		localTime = 0;
		authoritativeTime = 0;
	}

	public static void accept(int authoritative, boolean force) {
		authoritativeTime = authoritative;
		if (force) {
			localTime = authoritativeTime;
			return;
		}

		int diff = localTime - authoritativeTime;
		if (diff > NihilMantleCycle.TOTAL_CYCLE / 2)
			diff -= NihilMantleCycle.TOTAL_CYCLE;
		if (diff < -NihilMantleCycle.TOTAL_CYCLE / 2)
			diff += NihilMantleCycle.TOTAL_CYCLE;

		if (Math.abs(diff) > MAX_DRIFT) {
			localTime = authoritativeTime;
		}
	}

	public static int getLocalTime() {
		return localTime;
	}

	public static NihilMantleCycle.MantleWeights getWeights() {
		return NihilMantleCycle.weightsAt(localTime);
	}

	public static NihilMantle getCurrentMantle() {
		return getWeights().dominant();
	}
}