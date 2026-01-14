package festicore.business_logic;

import festicore.users_history.User;
import java.time.LocalDateTime;

public class PricingContext {
    private LocalDateTime when;
    private User user;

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