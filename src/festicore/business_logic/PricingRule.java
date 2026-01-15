package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;

/**
 * Contract for pricing rules that modify offer prices dynamically.
 * 
 * Rules are applied sequentially, each receiving the price modified by previous rules.
 * Allows extensible pricing strategies (time-based, demand-based, user-based, etc.).
 */
public interface PricingRule {
    /**
     * Applies pricing rule and returns modified price.
     * 
     * @param currentPrice Price after previous rules (or base price if first rule)
     * @param offer The offer being priced
     * @param ctx Pricing context (date, user) for rule evaluation
     * @return New price after rule application (may be unchanged)
     */
    Money apply(Money currentPrice, Offer offer, PricingContext ctx);
}