package festicore.business_logic;

import festicore.offers.Offer;
import festicore.offers.Pass;
import festicore.enums.AccessLevel;
import festicore.utility_locale.Money;

public class VipExclusiveRule implements PricingRule {

    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {

        // We check if the offer is a Pass (using the keyword instanceof)
        if (offer instanceof Pass) {
            Pass pass = (Pass) offer; // On "cast" l'offre en Pass pour accéder à ses méthodes

            //  If it's VIP or Backstage -> +15% “Prestige Tax”
            if (pass.getAccessLevel() == AccessLevel.VIP || pass.getAccessLevel() == AccessLevel.BACKSTAGE) {
                System.out.println(">>> [VipTax] Luxury access detected. Adding +15% prestige margin.");
                return currentPrice.multiply(1.15);
            }
        }

        // Sinon, prix norsmal (pour les billets standards ou activités)
        return currentPrice;
    }
}