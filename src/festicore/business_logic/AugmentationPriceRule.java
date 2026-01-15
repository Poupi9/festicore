package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Increases price as event date approaches (urgency-based pricing).
 * 
 * Applies cumulative +10% multipliers at key milestones: D-20, D-15, D-10, D-5, D-0.
 */
public class AugmentationPriceRule implements PricingRule {

    /**
     * Applies time-based price increases based on days until event.
     * 
     * @param currentPrice Price after previous rules
     * @param offer The offer being priced
     * @param ctx Pricing context containing current date/time
     * @return Price with time-based multipliers applied, or unchanged if >20 days remain
     */
    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {
        LocalDateTime eventStart = offer.getStartTime();

        if (eventStart == null) {
            return currentPrice;
        }
        long daysBefore = ChronoUnit.DAYS.between(ctx.getWhen(), eventStart);

        if (daysBefore > 20) {
            return currentPrice;
        }

        Money finalPrice = currentPrice;

        System.out.println("Zone critique détectée (" + daysBefore + " jours restants)");

        if (daysBefore <= 20) {
            finalPrice = finalPrice.multiply(1.10);
        }

        if (daysBefore <= 15) {
            finalPrice = finalPrice.multiply(1.10);
        }

        if (daysBefore <= 10) {
            finalPrice = finalPrice.multiply(1.10);
        }

        if (daysBefore <= 5) {
            finalPrice = finalPrice.multiply(1.10);
        }

        if (daysBefore <= 0) {
            finalPrice = finalPrice.multiply(1.10);
        }

        return finalPrice;
    }
}