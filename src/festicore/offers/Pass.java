package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.enums.AccessLevel;
import festicore.enums.OfferType;
import festicore.enums.PassKind;
import festicore.utility_locale.Money;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Pass extends Offer {
    private PassKind kind; //for the duration
    private AccessLevel accessLevel; //for the authorized area
    private LocalDateTime startDate; // Date of the begining of the Pass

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