package com.example.bedrockhitbox;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class BedrockElytraClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClientPlayNetworking.registerGlobalReceiver(BedrockElytra.STATE_PACKET, (client, handler, buf, sender) -> {
			boolean value = buf.readBoolean();
			client.execute(() -> ElytraState.enabled = value);
		});
	}
}
