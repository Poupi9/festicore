package festicore.sales;

import java.time.LocalDateTime;

/**
 * Represents the financial reimbursement issued to a user.
 * 
 * Immutably stores the refund amount and processing timestamp. Created automatically
 * during reservation cancellation to track financial transactions.
 */
public class Refund {
    private final double amount;
    private final LocalDateTime processedAt;

    /**
     * Creates a refund record with the specified amount.
     * 
     * Automatically captures the current timestamp as processing time.
     * 
     * @param amount The refund amount in the offer's currency
     */
    public Refund(double amount) {
        this.amount = amount;
        this.processedAt = LocalDateTime.now();
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }
}