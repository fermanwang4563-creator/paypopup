package com.example.paypopup;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Recognises incoming DonutSMP payment lines such as:
 *   Steve paid you $2.5K
 *   Steve paid you $ 1,500
 *   .BedrockName paid you $50M
 *
 * The whole line must match, so a player typing "Steve paid you $1M" in public chat
 * (which arrives with a name prefix) is ignored. "You paid Steve $5M" never matches.
 *
 * If DonutSMP changes its wording, this regex is the one thing to edit.
 */
public final class PaymentParser {

	private static final Pattern INCOMING = Pattern.compile(
		"^\\s*(\\.?[A-Za-z0-9_]{1,16})\\s+(?:has\\s+)?paid\\s+you\\s+\\$\\s?([0-9][0-9,]*(?:\\.[0-9]+)?\\s?[KkMmBbTt]?)\\s*$"
	);

	public record Payment(String payer, String amount) {}

	private PaymentParser() {}

	public static Optional<Payment> parse(String plainText) {
		if (plainText == null) {
			return Optional.empty();
		}
		Matcher m = INCOMING.matcher(plainText);
		if (!m.matches()) {
			return Optional.empty();
		}
		return Optional.of(new Payment(m.group(1), m.group(2).trim().toUpperCase()));
	}
}
