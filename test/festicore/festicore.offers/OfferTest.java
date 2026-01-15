package festicore.offers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*; // Import pour les assertEquals, assertTrue...

import festicore.enums.*;
import festicore.utility_locale.Money;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.HashSet;

public class OfferTest {

    @Test
    public void T03_shouldCreateDifferentOffersAndCheckPolymorphism() {
        // === 1. ARRANGE (Préparation des données) ===

        // Préparation pour un Ticket (besoin d'un set de dates)
        Set<LocalDate> dates = new HashSet<>();
        dates.add(LocalDate.of(2024, 6, 15));

        Money priceTicket = new Money(new BigDecimal("50.00"));
        Money pricePass = new Money(new BigDecimal("150.00"));

        // === 2. ACT (Action : Création des objets) ===

        // Création d'un Ticket (Classe fille 1)
        Ticket ticket = new Ticket(
                "Ticket Journée",
                priceTicket,
                100,
                TicketKind.DAY,
                dates
        );

        // Création d'un Pass (Classe fille 2)
        Pass pass = new Pass(
                "Pass VIP",
                pricePass,
                50,
                PassKind.THREE_DAYS,
                AccessLevel.VIP,
                LocalDateTime.of(2024, 6, 15, 10, 0)
        );

        // === 3. ASSERT (Vérification) ===

        // Vérification du Ticket
        assertEquals("Ticket Journée", ticket.getTitle());
        assertEquals(OfferType.TICKET, ticket.getType(), "Le type doit être TICKET");
        assertEquals(TicketKind.DAY, ticket.getKind());
        assertNotNull(ticket.getValidDates(), "Les dates ne doivent pas être nulles");

        // Vérification du Pass
        assertEquals("Pass VIP", pass.getTitle());
        assertEquals(OfferType.PASS, pass.getType(), "Le type doit être PASS");
        assertEquals(AccessLevel.VIP, pass.getAccessLevel());

        // Vérification Polymorphisme (Est-ce que Pass est bien une Offre ?)
        assertTrue(pass instanceof Offer, "Un Pass doit être une instance de Offer");
    }
}