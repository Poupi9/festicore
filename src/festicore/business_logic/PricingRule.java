package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;

public interface PricingRule {
    /**
     * apply price rules
     * @param currentPrice price before the next rule
     * @param offer
     * @param ctx the context (date, user ect..)
     * @return new price
     */
    Money apply(Money currentPrice, Offer offer, PricingContext ctx);
}