package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class AugmentationPriceRule implements PricingRule {

    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {
        LocalDateTime eventStart = offer.getStartTime();

        // Sécurité
        if (eventStart == null) {
            return currentPrice;
        }
        //time between the event and now
        long daysBefore = ChronoUnit.DAYS.between(ctx.getWhen(), eventStart);

        // before d-20: current price
        if (daysBefore > 20) {
            return currentPrice;
        }

        Money finalPrice = currentPrice;

        System.out.println(">>> [BusinessMan] Zone critique détectée (" + daysBefore + " jours restants)");

        // d-20
        if (daysBefore <= 20) {
            finalPrice = finalPrice.multiply(1.10); // +10%
        }

        // d-15
        if (daysBefore <= 15) {
            finalPrice = finalPrice.multiply(1.10); // +10% (cumulé)
        }

        // d-10
        if (daysBefore <= 10) {
            finalPrice = finalPrice.multiply(1.10);
        }

        // d-5
        if (daysBefore <= 5) {
            finalPrice = finalPrice.multiply(1.10);
        }

        // d 0
        if (daysBefore <= 0) {
            finalPrice = finalPrice.multiply(1.10);
        }

        return finalPrice;
    }
}