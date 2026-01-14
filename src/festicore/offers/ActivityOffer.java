package festicore.offers;

import festicore.enums.OfferType;
import festicore.enums.TicketKind;
import festicore.utility_locale.Money;

public class Ticket extends Offer {
    private TicketKind kind; // DAY ou THREE_DAYS

    public Ticket(String title, Money basePrice, int quotaTotal, TicketKind kind) {
        // On envoie les infos communes à la classe mère (Offer)
        super(title, basePrice, quotaTotal);
        this.kind = kind;
    }

    @Override
    public OfferType getType() {
        return OfferType.TICKET;
    }

    public TicketKind getKind() {
        return kind;
    }
}
