package festicore.business_logic;

import festicore.offers.Offer;
import festicore.utility_locale.Money;
import festicore.users_history.User;

public class LoyaltyRule implements PricingRule {

    @Override
    public Money apply(Money currentPrice, Offer offer, PricingContext ctx) {
        User user = ctx.getUser();

        // Sécurité si l'utilisateur n'est pas connecté
        if (user == null) return currentPrice;

        // On regarde le nombre de réservations dans l'historique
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
