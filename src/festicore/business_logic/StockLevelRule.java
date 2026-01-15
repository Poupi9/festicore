package festicore.business_logic;
import festicore.offers.Offer;
import festicore.utility_locale.Money;

/**
 * Increases price based on offer stock level (demand-based pricing).
 * 
 * Applies progressive price increases as offer fills: +10% at 50%, +25% at 75%,
 * +50% at 90% sold. No change if less than 50% sold.
 */
public class StockLevelRule implements PricingRule {

    /**
     * Applies stock-based price multiplier based on fill rate.
     * 
     * @param currentPrice Price after previous rules
     * @param offer The offer being priced
     * @param ctx Pricing context (not used by this rule)
     * @return Price with stock-based multiplier applied, or unchanged if <50% sold
     */
    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {
        int total = offer.getQuotaTotal();
        int remaining = offer.getQuotaRemaining();
        int sold = total - remaining;

        double fillRate = (sold * 100.0) / total;

        if (fillRate < 50) {
            return currentPrice;
        }

        System.out.println("High demand detected: " + String.format("%.1f", fillRate) + "% sold.");


        if (fillRate >= 90) {
            return currentPrice.multiply(1.50);
        } else if (fillRate >= 75) {
            return currentPrice.multiply(1.25);
        } else if (fillRate >= 50) {
            return currentPrice.multiply(1.10);
        }

        return currentPrice;
    }
}