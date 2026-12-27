package dev.donationalert;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Parses a server chat notification after Minecraft formatting has been removed.
 *
 * Expected plain-text message:
 * You received 1,000,000 from PlayerName
 *
 * Group 1 = amount, group 2 = sender name.
 */
public final class DonationMessageParser {
    private static final Pattern MINECRAFT_FORMATTING =
        Pattern.compile("(?i)§[0-9A-FK-ORX]");

    private Pattern successPattern = Pattern.compile(
        "(?i)^You received\\\\s+([0-9][0-9,._]*)\\\\s+from\\\\s+(.+?)\\\\s*$"
    );

    public void setSuccessPattern(String regex) {
        successPattern = Pattern.compile(regex);
    }

    public Optional<DonationEvent> parse(String rawMessage, String currency) {
        if (rawMessage == null) return Optional.empty();

        // Remove legacy Minecraft formatting codes before matching.
        String message = MINECRAFT_FORMATTING.matcher(rawMessage).replaceAll("").strip();

        Matcher matcher = successPattern.matcher(message);
        if (!matcher.matches()) return Optional.empty();

        try {
            long amount = Long.parseLong(
                matcher.group(1).replace(",", "").replace(".", "").replace("_", "")
            );
            String player = matcher.group(2).strip();

            return Optional.ofNullable(DonationEvent.of(player, amount, currency));
        } catch (RuntimeException ignored) {
            return Optional.empty();
        }
    }
}
