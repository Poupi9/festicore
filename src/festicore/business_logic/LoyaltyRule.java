package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;
import festicore.users_history.User;

/**
 * Increases price for frequent users (loyalty penalty pricing).
 * 
 * Applies progressive surcharges based on user's reservation history: +5% (>5),
 * +10% (>10), +15% (>15), +20% (>20). No change for new users or anonymous purchases.
 */
public class LoyaltyRule implements PricingRule {

    /**
     * Applies loyalty-based price increase based on user's purchase history.
     * 
     * @param currentPrice Price after previous rules
     * @param offer The offer being priced
     * @param ctx Pricing context containing user information
     * @return Price with loyalty multiplier applied, or unchanged for new/anonymous users
     */
    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {
        User user = ctx.getUser();

        if (user == null) return currentPrice;

        int reservationCount = user.getHistory().getEvents().size();

        if (reservationCount > 20) {
            System.out.println("Extrem frequency user detected. Adjusting margin (+5%)");
            return currentPrice.multiply(1.20);
        }

        else if (reservationCount > 15) {
            System.out.println("High frequency user detected. Adjusting margin (+15%)");
            return currentPrice.multiply(1.15);
        }

        else if (reservationCount > 10) {
            System.out.println("frequent user detected. Adjusting margin (+10%)");
            return currentPrice.multiply(1.10);
        }


        else if (reservationCount > 5) {
            System.out.println("frequent user detected. Adjusting margin (+5%)");
            return currentPrice.multiply(1.05);
        }

        return currentPrice;
    }
}
