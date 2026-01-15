package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.utility_locale.Money;
import festicore.enums.OfferStatus;
import festicore.enums.OfferType;
import java.util.UUID;
import java.time.LocalDateTime;

import festicore.infrastructure.CapacityExceededException;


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

/**
 * Abstract base class for all festival offers (tickets, passes, activities).
 * 
 * Manages common offer properties: pricing, quota tracking, and availability status.
 * Automatically updates status to SOLD_OUT when quota is exhausted. Subclasses must
 * implement getType() and getStartTime() to define offer-specific behavior.
 */
public abstract class Offer {
    protected UUID id;
    protected String title;
    protected Money basePrice;
    protected int quotaTotal;
    protected int quotaRemaining;
    protected OfferStatus status;

    /**
     * Creates a new offer with initial quota and active status.
     * 
     * Automatically generates a unique ID and initializes remaining quota to total.
     * 
     * @param title Display name of the offer
     * @param basePrice Base price before dynamic pricing rules
     * @param quotaTotal Maximum number of available units
     */
    public Offer(String title, Money basePrice, int quotaTotal) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.basePrice = basePrice;
        this.quotaTotal = quotaTotal;
        this.quotaRemaining = quotaTotal;
        this.status = OfferStatus.ACTIVE;
    }

    public Offer() {}

    /**
     * Returns the specific type of this offer.
     * 
     * @return The offer type (TICKET, PASS, or ACTIVITY)
     */
    public abstract OfferType getType();

    /**
     * Checks if the offer is currently available for purchase.
     * 
     * @return true if status is ACTIVE and quota remaining > 0, false otherwise
     */
    public boolean isAvailable() {
        return status == OfferStatus.ACTIVE && quotaRemaining > 0;
    }

    /**
     * Reserves one unit of the offer and decrements quota.
     * 
     * Automatically updates status to SOLD_OUT when quota reaches zero.
     * 
     * @throws CapacityExceededException if offer is not available (sold out or disabled)
     */
    public void reserveOne() {
        if (!isAvailable()) {
            throw new CapacityExceededException("Offer is Sold Out (Quota reached)");
        }
        this.quotaRemaining--;

        if (this.quotaRemaining == 0) {
            this.status = OfferStatus.SOLD_OUT;
        }
    }

    /**
     * Releases one unit back to inventory (used during cancellations).
     * 
     * Automatically reactivates offer status if it was previously SOLD_OUT.
     */
    public void releaseOne() {
        this.quotaRemaining++;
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

    /**
     * Returns the start date/time of the offer.
     * 
     * Implementation varies by offer type: tickets use earliest valid date,
     * passes use their start date, activities use their scheduled start time.
     * 
     * @return The start date/time, or null if not applicable
     */
    public abstract LocalDateTime getStartTime();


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
