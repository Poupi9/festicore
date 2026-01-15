package festicore.business_logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import festicore.offers.ActivityOffer;
import festicore.utility_locale.Money;

import festicore.infrastructure.CapacityExceededException;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

public class QuotaTest {

    @Test
    public void T05_shouldBlockPurchaseWhenQuotaExceeded() {
        // === 1. ARRANGE ===
        int maxPlaces = 100;

        ActivityOffer meetGreet = new ActivityOffer(
                "MeetGreet_01",
                new Money(new BigDecimal("50.00")),
                maxPlaces,
                null,
                LocalDateTime.of(2026, 6, 15, 14, 0),
                Duration.ofHours(1)
        );

        // quota full
        System.out.println("Simulation : Vente de 100 billets...");
        for (int i = 0; i < maxPlaces; i++) {
            meetGreet.reserveOne();
        }

        // Vérification befor the crash
        assertEquals(0, meetGreet.getQuotaRemaining());
        assertFalse(meetGreet.isAvailable());


        System.out.println("Attempt to purchase the place 101");


        Exception exception = assertThrows(CapacityExceededException.class, () -> {
            meetGreet.reserveOne();
        });


        System.out.println("⛔ Exception caught : " + exception.getMessage());
        assertEquals(0, meetGreet.getQuotaRemaining(), "The quota must not change");

        System.out.println("Test T05 correct");
    }
}