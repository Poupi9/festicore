package festicore.business_logic;
import festicore.offers.Offer;
import festicore.utility_locale.Money;


public class StockLevelRule implements PricingRule {

    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {
        int total = offer.getQuotaTotal();
        int remaining = offer.getQuotaRemaining();
        int sold = total - remaining;

        // Calcul du taux de remplissage en pourcentage
        double fillRate = (sold * 100.0) / total;

        // On ne touche à rien si c'est le début des ventes
        if (fillRate < 50) {
            return currentPrice;
        }

        System.out.println("High demand detected: " + String.format("%.1f", fillRate) + "% sold.");


        if (fillRate >= 90) {
            // nearly sold-out : +50%
            return currentPrice.multiply(1.50);
        } else if (fillRate >= 75) {
            // high demand  : +25%
            return currentPrice.multiply(1.25);
        } else if (fillRate >= 50) {
            // half places taked : +10%
            return currentPrice.multiply(1.10);
        }

        return currentPrice;
    }
}