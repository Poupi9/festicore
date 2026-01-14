package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;
import java.util.ArrayList;
import java.util.List;

public class PricingService {
    private List<PricingRule> rules;

    public PricingService() {
        this.rules = new ArrayList<>();
        this.rules.add(new AugmentationPriceRule()); // D-20
        this.rules.add(new StockLevelRule());        // Popularité
        this.rules.add(new LoyaltyRule());           // Fidélité
        this.rules.add(new VipExclusiveRule());      // Taxe VIP
    }

    public void addRule(PricingRule rule) {
        this.rules.add(rule);
    }

    public Money computePrice(Offer offer, PricingContext ctx) {
        // started price
        Money currentPrice = offer.getBasePrice();

        // apply rules one by one
        for (PricingRule rule : rules) {
            currentPrice = rule.apply(currentPrice, offer, ctx);
        }

        return currentPrice;
    }
}