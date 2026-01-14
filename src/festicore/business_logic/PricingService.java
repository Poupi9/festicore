package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;
import java.util.ArrayList;
import java.util.List;

public class PricingService {
    private List<PricingRule> rules;

    public PricingService() {
        this.rules = new ArrayList<>();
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