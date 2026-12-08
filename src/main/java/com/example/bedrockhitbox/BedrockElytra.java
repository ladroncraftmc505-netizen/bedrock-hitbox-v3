package com.example.bedrockhitbox;

import com.mojang.brigadier.arguments.BoolArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class BedrockElytra implements ModInitializer {
	public static final Identifier STATE_PACKET = new Identifier("bedrockhitbox", "state");

	@Override
	public void onInitialize() {
		System.out.println("[BedrockHitboxV3] loaded");
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
			dispatcher.register(CommandManager.literal("bedrockhitbox")
				.requires(src -> src.hasPermissionLevel(2) || src.getServer().isSingleplayer())
				.then(CommandManager.literal("on").executes(ctx -> {
					set(ctx.getSource().getServer(), true);
					ctx.getSource().sendFeedback(() -> Text.literal("Bedrock Elytra: ON"), true);
					return 1;
				}))
				.then(CommandManager.literal("off").executes(ctx -> {
					set(ctx.getSource().getServer(), false);
					ctx.getSource().sendFeedback(() -> Text.literal("Bedrock Elytra: OFF"), true);
					return 1;
				}))));

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> send(handler.player));
	}

	private static void set(MinecraftServer server, boolean value) {
		ElytraState.enabled = value;
		for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) {
			send(p);
			p.calculateDimensions();
		}
	}

	private static void send(ServerPlayerEntity player) {
		PacketByteBuf buf = PacketByteBufs.create();
		buf.writeBoolean(ElytraState.enabled);
		ServerPlayNetworking.send(player, STATE_PACKET, buf);
	}
}
