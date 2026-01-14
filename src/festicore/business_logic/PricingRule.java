package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;

public interface PricingRule {
    /**
     * Applique une règle de prix.
     * @param currentPrice Le prix actuel (après passage des règles précédentes)
     * @param offer L'offre concernée
     * @param ctx Le contexte (date, user...)
     * @return Le nouveau prix calculé
     */
    Money apply(Money currentPrice, Offer offer, PricingContext ctx);
}