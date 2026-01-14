package festicore.sales;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//Represents the record of a cancelled reservation.

public class Cancellation {
    private final LocalDateTime at;
    private final double refundPercentage;
    private final Refund refund;

    public Cancellation(Reservation reservation, double percentage) {
        this.at = LocalDateTime.now();
        this.refundPercentage = percentage;

        //Price of the offer * percentage
        java.math.BigDecimal priceBD = reservation.getOffer().getBasePrice().getAmount();
        double originalPrice = priceBD.doubleValue();

        double refundAmount = originalPrice * percentage;

        // We create the Refund object immediately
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