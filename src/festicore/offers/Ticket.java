package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.enums.OfferType;
import festicore.enums.TicketKind;
import festicore.utility_locale.Money;

import java.time.*;

import java.util.Set;
import java.util.Collections;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Ticket extends Offer {
    private TicketKind kind; // DAY or THREE_DAYS
    private Set<LocalDate> validDates;

    public Ticket(String title, Money basePrice, int quotaTotal, TicketKind kind, Set<LocalDate> validDates) {
        // On envoie les infos communes à la classe mère (Offer)
        super(title, basePrice, quotaTotal);
        this.kind = kind;
        this.validDates = validDates;
    }

    @Override
    public OfferType getType() {
        return OfferType.TICKET;
    }

    @Override
    public LocalDateTime getStartTime() {
        if (validDates == null || validDates.isEmpty()) {
            //  if no date is provided, return a distant date or null
            return null;
        }
        // takes the earliest date among the valid dates
        // set the time to 00h
        LocalDate firstDate = Collections.min(validDates);
        return firstDate.atStartOfDay();
    }

    public Set<LocalDate> getValidDates() {
        return validDates;
    }

    public TicketKind getKind() {
        return kind;
    }
}