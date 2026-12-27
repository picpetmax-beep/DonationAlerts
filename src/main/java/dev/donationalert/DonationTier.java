package dev.donationalert;

public enum DonationTier {
    TIER_I("PREMIUM", 1_000_000L),
    TIER_II("GOLDEN JACKPOT", 10_000_000L),
    TIER_III("ENERGY CORE", 50_000_000L),
    TIER_IV("GOLDEN JACKPOT", 100_000_000L),
    TIER_V("BLACK HOLE", 500_000_000L),
    TIER_VI("PLANET BREAKER", 1_000_000_000L);

    private final String displayName;
    private final long minimumAmount;

    DonationTier(String displayName, long minimumAmount) {
        this.displayName = displayName;
        this.minimumAmount = minimumAmount;
    }

    public String displayName() { return displayName; }
    public long minimumAmount() { return minimumAmount; }

    public static DonationTier fromAmount(long amount) {
        DonationTier result = null;
        for (DonationTier tier : values()) {
            if (amount >= tier.minimumAmount) result = tier;
        }
        return result;
    }
}
