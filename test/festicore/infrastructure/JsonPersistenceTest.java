package festicore.infrastructure;

import org.junit.jupiter.api.Test;
import festicore.users_history.User;
import festicore.sales.Reservation;
import festicore.offers.Pass; // On utilise Pass car Offer est abstrait
import festicore.utility_locale.Money;
import festicore.enums.PassKind;
import festicore.enums.AccessLevel;
import java.time.LocalDateTime;
import java.util.UUID;
import java.io.File;
import java.math.BigDecimal;

public class JsonPersistenceTest {

    @Test
    public void T06_shouldPersistDataAfterRestart() throws Exception {
        // 1. ARRANGE
        String testFilePath = "test_festival_data.json";
        JsonStorage storage = new JsonStorage(testFilePath);
        AppState originalState = new AppState();

        // Use Money class to create a price
        BigDecimal amount = BigDecimal.valueOf(85.50);
        Money price = new Money(amount);

        // create Alice account
        User alice = new User(UUID.randomUUID(), "Alice", "alice@test.com", "0600", "pass123");

        // create a VIP pass
        Pass rockPass = new Pass(
                "Rock Pass",
                price,
                100,
                PassKind.VIP,
                AccessLevel.STANDARD,
                LocalDateTime.now().plusDays(10)
        );

        // create the reservation
        Reservation res = new Reservation(alice, rockPass);
        alice.addReservation(res);

        // add the user to the global application before saving
        originalState.users.add(alice);

        // 2. ACT
        storage.save(originalState);
        AppState loadedState = storage.load();

        // 3. ASSERT
        if (loadedState.users.isEmpty()) {
            throw new Exception("T06 FAILED: No users loaded from JSON!");
        }

        //Retrieve the loaded version of Alice
        User loadedUser = loadedState.users.get(0);

        // Verify the Reservation list
        if (loadedUser.getReservations().isEmpty()) {
            throw new Exception("T06 FAILED: Reservation was lost!");
        }

        Reservation loadedRes = loadedUser.getReservations().get(0);

        // compare the original price amount with the reloaded one
        double originalAmount = amount.doubleValue();
        double loadedAmount = loadedRes.getOffer().getBasePrice().getAmount().doubleValue();

        if (originalAmount != loadedAmount) {
            throw new Exception("T06 FAILED: Price mismatch! Expected: " + originalAmount + ", Got: " + loadedAmount);
        }

        //verify that the ActivityHistory was preserved
        if (loadedUser.getHistory().getEvents().isEmpty()) {
            throw new Exception("T06 FAILED: History events were lost!");
        }

        System.out.println("T06 SUCCESS: Persistence verified with Théo's Pass and Money classes");

        // cleanup
        new File(testFilePath).delete();
    }
}