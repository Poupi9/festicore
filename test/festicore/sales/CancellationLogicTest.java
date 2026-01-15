package festicore.sales;

import org.junit.jupiter.api.Test;
import festicore.users_history.User;
import festicore.offers.Pass;
import festicore.utility_locale.Money;
import festicore.enums.PassKind;
import festicore.enums.AccessLevel;
import festicore.enums.ReservationStatus;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.UUID;

public class CancellationLogicTest {

    @Test
    public void T09_shouldApplyPartialRefundAtDMinusOne() throws Exception {
        // ARRANGE

        // 1000€ Pass VIP created
        Money price = new Money(new BigDecimal("1000.00"));
        int initialQuota = 100;

        // +25H before the concert
        LocalDateTime eventDate = LocalDateTime.now().plusHours(25);

        Pass vipPass = new Pass("VIP Festival", price, initialQuota,
                PassKind.VIP, AccessLevel.VIP, eventDate);

        User alice = new User(UUID.randomUUID(), "Alice", "a@a.com", "06", "pwd");
        Reservation res = new Reservation(alice, vipPass);

        // buy one ticket to simulate the decrease of quota 100->99
        vipPass.reserveOne();
        int quotaAfterPurchase = vipPass.getQuotaRemaining(); // must be 99

        //ACT
        res.cancel();

        //ASSERT
        // verify the status
        if (res.getStatus() != ReservationStatus.CANCELLED) {
            throw new Exception("T09 FAILED: Status should be CANCELLED");
        }

        // verify the amount of refund (50% * 1000 = 500)
        double refundedAmount = res.getCancellation().getRefund().getAmount();
        if (refundedAmount != 500.0) {
            throw new Exception("T09 FAILED: Refund should be 500.0 but was " + refundedAmount);
        }

        // verify quota +1 => 100
        int finalQuota = vipPass.getQuotaRemaining();
        if (finalQuota != initialQuota) {
            throw new Exception("T09 FAILED: Quota should be back to " + initialQuota + " but is " + finalQuota);
        }

        double amount = res.getCancellation().getRefund().getAmount();
        System.out.println("T09 SUCCESS | Status: " + res.getStatus() + " | Refunded: " + amount + "€ | Stock: " + vipPass.getQuotaRemaining());
    }
}