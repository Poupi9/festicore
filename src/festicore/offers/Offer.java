package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.utility_locale.Money;
import festicore.enums.OfferStatus;
import festicore.enums.OfferType;
import java.util.UUID;
import java.time.LocalDateTime;

//
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Pass.class, name = "pass"),
        @JsonSubTypes.Type(value = Ticket.class, name = "ticket"),
        @JsonSubTypes.Type(value = ActivityOffer.class, name = "activity")
})
@JsonIgnoreProperties(ignoreUnknown = true)

public abstract class Offer {
    protected UUID id;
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

    public Offer() {}

    // each subclass must say who he is
    public abstract OfferType getType();

    public boolean isAvailable() {
        return status == OfferStatus.ACTIVE && quotaRemaining > 0;
    }

    // when reservation is confirmed
    public void reserveOne() {
        if (!isAvailable()) {
            // Une exception spécifique serait mieux, mais celle-ci fait l'affaire pour l'instant
            throw new IllegalStateException("the offer is no longer available (Sold Out)");
        }
        this.quotaRemaining--;

        // Mise à jour automatique du statut
        if (this.quotaRemaining == 0) {
            this.status = OfferStatus.SOLD_OUT;
        }
    }

    // when reservation is canceled
    public void releaseOne() {
        this.quotaRemaining++;
        // Si c'était complet, ça redevient disponible
        if (this.status == OfferStatus.SOLD_OUT) {
            this.status = OfferStatus.ACTIVE;
        }
    }

    public int getQuotaTotal() {
        return quotaTotal;
    }

    public int getQuotaRemaining() {
        return quotaRemaining;
    }

    public abstract LocalDateTime getStartTime();

    //  standards getters
    public UUID getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public Money getBasePrice() {
        return basePrice;
    }
}
