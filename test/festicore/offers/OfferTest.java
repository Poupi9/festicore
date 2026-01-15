import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import festicore.enums.*;
import festicore.utility_locale.Money;
import festicore.offers.Ticket;
import festicore.offers.Pass;
import festicore.offers.Offer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class OfferTest {

    @Test
    public void T03_shouldCreateDifferentOffersAndCheckPolymorphism() {
        // 1. ARRANGE (Préparation des données)
        Money priceTicket = new Money(new BigDecimal("45.00"));
        Money pricePass = new Money(new BigDecimal("120.00"));

        // Préparation des dates pour le ticket (Set)
        Set<LocalDate> ticketDates = new HashSet<>();
        ticketDates.add(LocalDate.of(2026, 6, 15));

        // 2. ACT (Exécution : Création des objets)

        // Création d'un Ticket (Enfant 1)
        Ticket ticket = new Ticket(
                "Ticket Jeudi",
                priceTicket,
                200,
                TicketKind.DAY,
                ticketDates
        );

        // Création d'un Pass (Enfant 2)
        Pass pass = new Pass(
                "Pass VIP Gold",
                pricePass,
                50,
                PassKind.THREE_DAYS,
                AccessLevel.VIP,
                LocalDateTime.of(2026, 6, 15, 10, 0)
        );

        // 3. ASSERT (Vérifications avec messages de Geoffrey)

        // --- Vérifications sur le Ticket ---
        assertNotNull(ticket.getId(), "L'ID du ticket ne doit pas être nul après création");
        assertEquals("Ticket Jeudi", ticket.getTitle(), "Le titre du ticket doit correspondre");
        assertEquals(OfferType.TICKET, ticket.getType(), "Le type retourné doit être TICKET");
        assertEquals(TicketKind.DAY, ticket.getKind(), "Le genre du ticket doit être DAY");

        // --- Vérifications sur le Pass ---
        assertNotNull(pass.getId(), "L'ID du pass ne doit pas être nul");
        assertEquals("Pass VIP Gold", pass.getTitle(), "Le titre du pass doit correspondre");
        assertEquals(OfferType.PASS, pass.getType(), "Le type retourné doit être PASS");
        assertEquals(AccessLevel.VIP, pass.getAccessLevel(), "Le niveau d'accès doit être VIP");

        // --- Vérification du Polymorphisme (Le cœur du test) ---
        assertTrue(ticket instanceof Offer, "Le Ticket doit être une instance de la classe mère Offer");
        assertTrue(pass instanceof Offer, "Le Pass doit être une instance de la classe mère Offer");

        // Vérification des prix (Bonus)
        assertEquals(priceTicket, ticket.getBasePrice(), "Le prix du ticket doit être bien enregistré");
    }
}