package festicore.business_logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import festicore.offers.Pass;
import festicore.enums.PassKind;
import festicore.enums.AccessLevel;
import festicore.utility_locale.Money;
// import festicore.users_history.User; // Not needed for this specific test

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DynamicPricingTest {

    @Test
    public void T08_shouldIncreasePriceWhenDemandIsHigh() {
        System.out.println("--- test T08: dynamic pricing---");

        // initial conditions
        PricingService pricingService = new PricingService();

        LocalDateTime eventDate = LocalDateTime.of(2026, 6, 15, 10, 0);

        LocalDateTime contextDate = LocalDateTime.of(2026, 1, 1, 10, 0);
        PricingContext context = new PricingContext(contextDate, null); // No user needed

        Money basePrice = new Money(new BigDecimal("50.00"));
        int capacity = 100;

        // low demand scenario
        Pass offerA = new Pass("Chill Pass (Low Demand)", basePrice, capacity, PassKind.DAY_PASS, AccessLevel.STANDARD, eventDate);

        // high demand scenario
        Pass offerB = new Pass("Hype Pass (High Demand)", basePrice, capacity, PassKind.DAY_PASS, AccessLevel.STANDARD, eventDate);


        // 10% ticket taked
        System.out.println("Simulation: selling 10 tickets for Offer A");
        for (int i = 0; i < 10; i++) offerA.reserveOne();

        // 95% tickets taked
        System.out.println("Simulation: selling 95 tickets for Offer B");
        for (int i = 0; i < 95; i++) offerB.reserveOne();

        // calculate final prices
        Money priceA = pricingService.computePrice(offerA, context);
        Money priceB = pricingService.computePrice(offerB, context);

        // verification
        System.out.println("Price A (10% filled): " + priceA);
        System.out.println("Price B (95% filled): " + priceB);

        // option A
        assertEquals(0, priceA.getAmount().compareTo(new BigDecimal("50.00")),
                "Price A should remain at base price (50.00)");

        // option B
        assertTrue(priceB.getAmount().compareTo(priceA.getAmount()) > 0,
                "Price B (High Demand) must be strictly higher than Price A");


        assertEquals(0, priceB.getAmount().compareTo(new BigDecimal("75.00")),
                "Price B should be increased by 50% (75.00)");

        System.out.println("✅ Test T08 Passed: The algorithm reacts correctly to scarcity.");
    }
}
