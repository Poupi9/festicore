package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.enums.AccessLevel;
import festicore.enums.OfferType;
import festicore.enums.PassKind;
import festicore.utility_locale.Money;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)

/**
 * Represents a festival pass with duration and access level.
 * 
 * Passes provide access for multiple days (DAY_PASS, WEEKEND, VIP, BACKSTAGE)
 * with different access privileges. Start time is the pass activation date.
 */
public class Pass extends Offer {
    private PassKind kind;
    private AccessLevel accessLevel;
    private LocalDateTime startDate;

    /**
     * Creates a pass offer with duration and access privileges.
     * 
     * @param title Display name of the pass
     * @param basePrice Base price before dynamic pricing
     * @param quotaTotal Maximum number of passes available
     * @param kind Pass duration type (DAY_PASS, WEEKEND, VIP, BACKSTAGE)
     * @param accessLevel Access privileges (STANDARD, VIP, BACKSTAGE)
     * @param startDate Activation date/time of the pass
     */
    public Pass(String title, Money basePrice, int quotaTotal, PassKind kind, AccessLevel accessLevel, LocalDateTime startDate) {
        super(title, basePrice, quotaTotal);
        this.kind = kind;
        this.accessLevel = accessLevel;
        this.startDate = startDate;
    }

    public Pass(){}

    @Override
    public OfferType getType() {
        return OfferType.PASS;
    }

    @Override
    public LocalDateTime getStartTime() {
        return startDate;
    }

    public PassKind getKind() {
        return kind;
    }
    public AccessLevel getAccessLevel() {
        return accessLevel;
    }
}