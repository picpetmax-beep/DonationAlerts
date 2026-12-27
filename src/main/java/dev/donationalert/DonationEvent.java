package dev.donationalert;

public record DonationEvent(String playerName, long amount, String currency, DonationTier tier) {
    public static DonationEvent of(String playerName, long amount, String currency) {
        if (playerName == null || playerName.isBlank() || amount < 1_000_000L) return null;
        DonationTier tier = DonationTier.fromAmount(amount);
        return tier == null ? null : new DonationEvent(playerName, amount, currency, tier);
    }
}
