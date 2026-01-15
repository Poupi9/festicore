package festicore.sales;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents the record of a cancelled reservation with refund calculation.
 * 
 * Immutably stores cancellation timestamp, refund percentage, and automatically
 * calculates the refund amount from the original offer price. Created during
 * reservation cancellation to maintain audit trail.
 */
public class Cancellation {
    private final LocalDateTime at;
    private final double refundPercentage;
    private final Refund refund;

    /**
     * Creates a cancellation record and calculates refund amount.
     * 
     * Extracts the original offer price, applies the refund percentage, and creates
     * a Refund object with the calculated amount. Captures current timestamp.
     * 
     * @param reservation The cancelled reservation
     * @param percentage Refund percentage (0.0 to 1.0, e.g., 0.5 for 50%)
     */
    public Cancellation(Reservation reservation, double percentage) {
        this.at = LocalDateTime.now();
        this.refundPercentage = percentage;

        java.math.BigDecimal priceBD = reservation.getOffer().getBasePrice().getAmount();
        double originalPrice = priceBD.doubleValue();

        double refundAmount = originalPrice * percentage;

        this.refund = new Refund(refundAmount);
    }

    public LocalDateTime getAt() {
        return at;
    }
    public double getRefundPercentage() {
        return refundPercentage;
    }
    public Refund getRefund() {
        return refund;
    }
}