package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;
import java.util.ArrayList;
import java.util.List;

/**
 * Applies dynamic pricing rules to compute final offer prices.
 */
public class PricingService {
    private List<PricingRule> rules;

    /**
     * Creates pricing service with default rule chain.
     * 
     * Initializes with: augmentation (time-based), stock level, loyalty, and VIP rules.
     */
    public PricingService() {
        this.rules = new ArrayList<>();
        this.rules.add(new AugmentationPriceRule());
        this.rules.add(new StockLevelRule());
        this.rules.add(new LoyaltyRule());
        this.rules.add(new VipExclusiveRule());
    }

    /**
     * Adds a custom pricing rule to the chain.
     * 
     * @param rule The pricing rule to add
     */
    public void addRule(PricingRule rule) {
        this.rules.add(rule);
    }

    /**
     * Computes final price by applying all pricing rules sequentially.
     * 
     * Starts with base price and applies each rule in order. Each rule receives
     * the price modified by previous rules.
     * 
     * @param offer The offer to price
     * @param ctx Pricing context (date, user) for rule evaluation
     * @return Final computed price after all rules applied
     */
    public Money computePrice(Offer offer, PricingContext ctx) {
        Money currentPrice = offer.getBasePrice();

        for (PricingRule rule : rules) {
            currentPrice = rule.apply(currentPrice, offer, ctx);
        }

        return currentPrice;
    }
}