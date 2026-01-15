package festicore.sales;

import java.time.temporal.ChronoUnit;
import java.util.UUID;
import java.time.LocalDateTime;
import festicore.infrastructure.InvalidCancellationException;
import com.fasterxml.jackson.annotation.JsonIgnore;

import festicore.users_history.User;
import festicore.offers.Offer; // nom du package que théo va créer
import festicore.enums.ReservationStatus;

//Manages the booking logic and the cancellation policy

public class Reservation {

    private UUID id;
    @JsonIgnore //need to stop infinit recursion
    private User user;
    private Offer offer; //this must have the same name Core & program
    private LocalDateTime bookingDate;
    private ReservationStatus status;

    // A reservation may have only one cancellation record !
    private Cancellation cancellation;

    public Reservation(User user, Offer offer) {
        this.id = UUID.randomUUID();
        this.user = user;
        this.offer = offer;
        this.bookingDate = LocalDateTime.now();
        this.status = ReservationStatus.ACTIVE;
    }

    public Reservation() {}
    /* Cancellation Rules
    Less than 24 hours before the event: Cancellation not possible, no refund.
    Between 24 hours and 7 days before: Cancellation possible, 50% refund.
    More than 7 days before: Cancellation possible, 100% refund.
    */
    public void cancel() throws InvalidCancellationException {
        LocalDateTime eventStart = this.offer.getStartTime();
        LocalDateTime now = LocalDateTime.now();

        // current time minus eventStart.
        long hoursUntilEvent = ChronoUnit.HOURS.between(now, eventStart);

        // Cancellation impossible
        if (hoursUntilEvent < 24) {
            throw new InvalidCancellationException("Cancellation not possible: less than 24 hours before the event.");
        }

        //Determine the reimbursement percentage
        double refundPercentage;
        if(hoursUntilEvent > 168){ //168 = 7 * 24h
            refundPercentage = 1.0; //100%
        } else {
            refundPercentage = 0.5; //50%
        }

        //Create the Cancellation object (which will create the Refund)
        this.status = ReservationStatus.CANCELLED;
        this.cancellation = new Cancellation(this, refundPercentage);

        System.out.println("Reservation canceled. Refund:"+ (refundPercentage * 100) + "%");

        this.offer.releaseOne(); // quota +1
    }

    public UUID getId() { return id; }
    public User getUser() { return user; }
    public Offer getOffer() { return offer; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public ReservationStatus getStatus() { return status; }
    public Cancellation getCancellation() { return cancellation; }

}
