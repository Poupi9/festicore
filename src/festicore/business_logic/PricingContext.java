package festicore.business_logic;

import festicore.users_history.User;
import java.time.LocalDateTime;

/**
 * Context information for pricing rule evaluation.
 * 
 * Provides temporal and user information needed by pricing rules to make
 * dynamic pricing decisions (time until event, user loyalty, etc.).
 */
public class PricingContext {
    private LocalDateTime when;
    private User user;

    /**
     * Creates pricing context with timestamp and user information.
     * 
     * @param when Current date/time for time-based pricing calculations
     * @param user User making the purchase (null for anonymous users)
     */
    public PricingContext(LocalDateTime when, User user) {
        this.when = when;
        this.user = user;
    }

    public LocalDateTime getWhen() {
        return when;
    }

    public User getUser() {
        return user;
    }
}