package uz.ihamkor.loyalty;

/**
 * Helper invoked from lsFusion as an InternalAction. Computes loyalty points for a
 * completed order. Domain rules live in the .lsf modules; this Java side is arithmetic only.
 */
public class LoyaltyAccrualAction {

    /** 1 point per 1000 UZS spent, rounded down. */
    public long pointsFor(long amountUzs) {
        if (amountUzs <= 0) {
            return 0;
        }
        return amountUzs / 1000;
    }
}
