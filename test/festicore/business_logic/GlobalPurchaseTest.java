package festicore.business_logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

// Imports Théo
import festicore.offers.Pass;
import festicore.enums.PassKind;
import festicore.enums.AccessLevel;
import festicore.utility_locale.Money;
import festicore.enums.OfferStatus;

// Imports Geoffrey
import festicore.users_history.User;
import festicore.users_history.ActionEvent;
import festicore.users_history.ActivityHistory;
import festicore.enums.ActionType;
import festicore.sales.Reservation;

public class GlobalPurchaseTest {

    @Test
    public void T04_1_StandardPurchase_BookingCycle() {
        System.out.println("\n=== 🏁 DÉBUT TEST T04.1 (PROCESSUS D'ACHAT) ===");

        // --- 1. ARRANGE ---
        User alice = new User(
                UUID.randomUUID(),
                "Alice Dupont",
                "alice@fest.com",
                "0601020304",
                "password123"
        );

        Pass pass1Jour = new Pass(
                "Pass 1 Jour",
                new Money(new BigDecimal("50.00")),
                10,
                PassKind.DAY_PASS, // CORRIGÉ : Utilisation du bon nom de l'Enum
                AccessLevel.STANDARD,
                LocalDateTime.of(2026, 6, 15, 10, 0)
        );

        // --- 2. ACT ---
        boolean paymentSuccess = true;

        if (paymentSuccess) {
            pass1Jour.reserveOne();

            // CORRECTION ICI : On retire le UUID, le constructeur ne prend que (User, Offer)
            Reservation reservation = new Reservation(alice, pass1Jour);

            alice.addReservation(reservation);
        }

        // --- 3. ASSERT ---
        assertEquals(9, pass1Jour.getQuotaRemaining(), "Le stock doit avoir diminué.");
        assertEquals(1, alice.getReservations().size(), "Alice doit avoir 1 réservation.");

        // Vérif Historique
        ActivityHistory history = alice.getHistory();
        List<ActionEvent> events = history.getEvents();
        assertFalse(events.isEmpty(), "L'historique ne doit pas être vide.");
        assertEquals(ActionType.PURCHASE, events.get(events.size() - 1).getType());

        System.out.println("✅ T04.1 VALIDÉ");
    }

    @Test
    public void T04_2_HistoryConsultation_Display() {
        System.out.println("\n=== 🏁 DÉBUT TEST T04.2 (CONSULTATION) ===");

        // --- 1. ARRANGE ---
        User bob = new User(UUID.randomUUID(), "Bob Dylan", "bob@fest.com", "0777777777", "folk123");

        Pass passVIP = new Pass(
                "Pass VIP",
                new Money(new BigDecimal("200.00")),
                5,
                PassKind.THREE_DAYS, // Vérifie que c'est bien le nom dans ton Enum, sinon change-le
                AccessLevel.VIP,
                LocalDateTime.of(2026, 6, 15, 10, 0)
        );

        // CORRECTION ICI AUSSI : On retire le UUID
        Reservation oldRes = new Reservation(bob, passVIP);

        bob.addReservation(oldRes);

        // --- 2. ACT ---
        List<Reservation> mesResa = bob.getReservations();
        List<ActionEvent> monHistorique = bob.getHistory().getEvents();

        // --- 3. ASSERT ---
        assertEquals(1, mesResa.size());

        boolean foundPurchase = false;
        for (ActionEvent evt : monHistorique) {
            if (evt.getType() == ActionType.PURCHASE) {
                foundPurchase = true;
            }
        }

        assertTrue(foundPurchase, "On doit retrouver la trace de l'achat.");
        System.out.println("✅ T04.2 VALIDÉ");
    }
}