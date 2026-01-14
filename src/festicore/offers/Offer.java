package festicore.offers;

import festicore.utility_locale.Money;
import festicore.enums.OfferStatus;
import festicore.enums.OfferType;
import java.util.UUID;

public abstract class Offer {
    protected UUID id; // Protected pour que les enfants y accèdent si besoin
    protected String title;
    protected Money basePrice;
    protected int quotaTotal;
    protected int quotaRemaining;
    protected OfferStatus status;

    public Offer(String title, Money basePrice, int quotaTotal) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.basePrice = basePrice;
        this.quotaTotal = quotaTotal;
        this.quotaRemaining = quotaTotal;
        this.status = OfferStatus.ACTIVE;
    }

    // Méthode abstraite : Chaque enfant DOIT dire qui il est
    public abstract OfferType getType();

    // Logique métier de base
    public boolean isAvailable() {
        return status == OfferStatus.ACTIVE && quotaRemaining > 0;
    }

    // Getters standards...
    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public Money getBasePrice() { return basePrice; }
}
