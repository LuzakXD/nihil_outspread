package com.lzk.nihiloutspread.nihil.mantle;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber
public class NihilMantleNetwork {

	public record Payload(int localTime, boolean force) implements CustomPacketPayload {
		public static final ResourceLocation ID = ResourceLocation.parse("nihil_outspread:nihil_mantle");
		public static final Type<Payload> TYPE = new Type<>(ID);
		public static final StreamCodec<FriendlyByteBuf, Payload> CODEC = StreamCodec.of(
				(buf, p) -> {
					buf.writeVarInt(p.localTime());
					buf.writeBoolean(p.force());
				},
				buf -> new Payload(buf.readVarInt(), buf.readBoolean()));

		@Override
		public Type<? extends CustomPacketPayload> type() {
			return TYPE;
		}
	}

	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar("1");
		registrar.playToClient(
				Payload.TYPE,
				Payload.CODEC,
				(payload, context) -> context.enqueueWork(
						() -> NihilMantleClient.accept(payload.localTime(), payload.force())));
	}

	public static void broadcast(int localTime) {
		PacketDistributor.sendToAllPlayers(new Payload(localTime, false));
	}

	public static void sendTo(ServerPlayer player, int localTime, boolean force) {
		PacketDistributor.sendToPlayer(player, new Payload(localTime, force));
	}
}