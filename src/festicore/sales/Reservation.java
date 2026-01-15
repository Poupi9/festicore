package festicore.sales;

import java.time.temporal.ChronoUnit;
import java.util.UUID;
import java.time.LocalDateTime;
import festicore.infrastructure.InvalidCancellationException;
import com.fasterxml.jackson.annotation.JsonIgnore;

import festicore.users_history.User;
import festicore.offers.Offer;
import festicore.enums.ReservationStatus;

/**
 * Represents a user's reservation for a festival offer.
 * 
 * Manages booking lifecycle (active, cancelled) and enforces cancellation policies
 * based on time remaining before the event. Automatically calculates refund percentages
 * and releases offer quota upon cancellation.
 */
public class Reservation {

    private UUID id;
    @JsonIgnore
    private User user;
    private Offer offer;
    private LocalDateTime bookingDate;
    private ReservationStatus status;

    private Cancellation cancellation;

    /**
     * Creates a new active reservation for a user and offer.
     * 
     * Automatically generates a unique ID, captures booking timestamp, and sets
     * status to ACTIVE. The offer's quota is consumed separately via CapacityManager.
     * 
     * @param user The user making the reservation
     * @param offer The offer being reserved
     */
    public Reservation(User user, Offer offer) {
        this.id = UUID.randomUUID();
        this.user = user;
        this.offer = offer;
        this.bookingDate = LocalDateTime.now();
        this.status = ReservationStatus.ACTIVE;
    }

    public Reservation() {}

    /**
     * Cancels the reservation and calculates refund based on cancellation policy.
     * 
     * Enforces business rules:
     * - Less than 24h before event: cancellation forbidden
     * - 24h to 7 days: 50% refund
     * - More than 7 days: 100% refund
     * 
     * Automatically creates Cancellation record, updates status, and releases
     * the offer quota back to inventory.
     * 
     * @throws InvalidCancellationException if cancellation is attempted less than 24 hours before the event
     */
    public void cancel() throws InvalidCancellationException {
        LocalDateTime eventStart = this.offer.getStartTime();
        LocalDateTime now = LocalDateTime.now();

        long hoursUntilEvent = ChronoUnit.HOURS.between(now, eventStart);

        if (hoursUntilEvent < 24) {
            throw new InvalidCancellationException("Cancellation not possible: less than 24 hours before the event.");
        }

        double refundPercentage;
        if(hoursUntilEvent > 168) {
            refundPercentage = 1.0;
        } else {
            refundPercentage = 0.5;
        }

        this.status = ReservationStatus.CANCELLED;
        this.cancellation = new Cancellation(this, refundPercentage);

        System.out.println("Reservation canceled. Refund:"+ (refundPercentage * 100) + "%");

        this.offer.releaseOne();
    }

    public UUID getId() { return id; }
    public User getUser() { return user; }
    public Offer getOffer() { return offer; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public ReservationStatus getStatus() { return status; }
    public Cancellation getCancellation() { return cancellation; }

}
