package festicore.sales;

import java.time.LocalDateTime;

//Represents the financial reimbursement issued to a user.

public class Refund {
    private final double amount;
    private final LocalDateTime processedAt;


    public Refund(double amount) {
        this.amount = amount;
        // capture the moment when the refund is proceded
        this.processedAt = LocalDateTime.now();
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }
}