package uz.ihamkor.loyalty;

/** dev baseline: loyalty tier thresholds (points). */
public enum LoyaltyTier {
    BRONZE(0), SILVER(1000), GOLD(5000);

    public final int minPoints;
    LoyaltyTier(int minPoints) { this.minPoints = minPoints; }
}
