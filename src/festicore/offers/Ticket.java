package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.enums.OfferType;
import festicore.enums.TicketKind;
import festicore.utility_locale.Money;

import java.time.*;

import java.util.Set;
import java.util.Collections;

@JsonIgnoreProperties(ignoreUnknown = true)

/**
 * Represents a festival ticket valid for specific date(s).
 * 
 * Tickets can be single-day (DAY) or multi-day (THREE_DAYS) and are valid
 * only for the dates specified in validDates. Start time is calculated as
 * the earliest valid date at midnight.
 */
public class Ticket extends Offer {
    private TicketKind kind;
    private Set<LocalDate> validDates;

    /**
     * Creates a ticket offer valid for specific dates.
     * 
     * @param title Display name of the ticket
     * @param basePrice Base price before dynamic pricing
     * @param quotaTotal Maximum number of tickets available
     * @param kind Ticket duration type (DAY or THREE_DAYS)
     * @param validDates Set of dates when this ticket is valid
     */
    public Ticket(String title, Money basePrice, int quotaTotal, TicketKind kind, Set<LocalDate> validDates) {
        super(title, basePrice, quotaTotal);
        this.kind = kind;
        this.validDates = validDates;
    }

    @Override
    public OfferType getType() {
        return OfferType.TICKET;
    }

    /**
     * Returns the start time as the earliest valid date at midnight.
     * 
     * @return LocalDateTime of the earliest valid date at 00:00, or null if no dates set
     */
    @Override
    public LocalDateTime getStartTime() {
        if (validDates == null || validDates.isEmpty()) {
            return null;
        }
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