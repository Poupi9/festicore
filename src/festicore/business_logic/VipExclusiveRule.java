package festicore.business_logic;

import festicore.offers.Offer;
import festicore.offers.Pass;
import festicore.enums.AccessLevel;
import festicore.utility_locale.Money;

/**
 * Applies prestige surcharge for VIP and Backstage passes.
 */
public class VipExclusiveRule implements PricingRule {

    /**
     * Applies VIP prestige surcharge for luxury access passes.
     * 
     * @param currentPrice Price after previous rules
     * @param offer The offer being priced (must be Pass type)
     * @param ctx Pricing context (not used by this rule)
     * @return Price with +15% surcharge for VIP/BACKSTAGE passes, unchanged otherwise
     */
    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {

        if (offer instanceof Pass) {
            Pass pass = (Pass) offer;

            if (pass.getAccessLevel() == AccessLevel.VIP || pass.getAccessLevel() == AccessLevel.BACKSTAGE) {
                System.out.println(">>> [VipTax] Luxury access detected. Adding +15% prestige margin.");
                return currentPrice.multiply(1.15);
            }
        }

        return currentPrice;
    }
}