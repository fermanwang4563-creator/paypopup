package com.example.paypopup;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PayPopupClient implements ClientModInitializer {

	public static final String MOD_ID = "paypopup";
	private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// DonutSMP can deliver the same line twice; ignore an identical line within this window.
	private static final long DUPLICATE_WINDOW_MS = 750L;

	private static String lastLine = "";
	private static long lastLineTime = 0L;

	@Override
	public void onInitializeClient() {
		// DonutSMP sends payment notices as system ("game") messages, not player chat.
		ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
			if (overlay) {
				return; // action bar text
			}
			handleLine(message.getString());
		});
		LOGGER.info("Pay Popup loaded");
	}

	private static void handleLine(String line) {
		PaymentParser.parse(line).ifPresent(payment -> {
			long now = System.currentTimeMillis();
			if (line.equals(lastLine) && now - lastLineTime < DUPLICATE_WINDOW_MS) {
				return;
			}
			lastLine = line;
			lastLineTime = now;

			Minecraft mc = Minecraft.getInstance();
			mc.execute(() -> SystemToast.add(
				mc.getToastManager(),
				SystemToast.SystemToastId.PERIODIC_NOTIFICATION,
				Component.literal("bro wasting money on eldorado again"),
				Component.literal(payment.payer() + " paid you $" + payment.amount())
			));
		});
	}
}
