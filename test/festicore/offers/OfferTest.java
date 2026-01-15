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
import java.util.ArrayList;
import java.util.List;

public class OfferTest {

    @Test
    public void T12_shouldHandleHeterogeneousListOfOffers() {

        List<Offer> panier = new ArrayList<>();

        Ticket ticket = new Ticket("Ticket Test", new Money(new BigDecimal("50")), 100, TicketKind.DAY, new HashSet<>(Set.of(LocalDate.now())));
        Pass pass = new Pass("Pass Test", new Money(new BigDecimal("150")), 50, PassKind.THREE_DAYS, AccessLevel.VIP, LocalDateTime.now());

        panier.add(ticket);
        panier.add(pass);


        // Consigne : "list accept both objects "
        assertEquals(2, panier.size(), "the list must contain 2 different offers.");


        System.out.println("--- Test T12 :  Polymorphic Display---");

        for (Offer offer : panier) {
            // the system must caught the real type
            System.out.println("Offre : " + offer.getTitle() + " -> Type : " + offer.getType());

            // check
            if (offer.getTitle().contains("Ticket")) {
                assertEquals(OfferType.TICKET, offer.getType());
            } else if (offer.getTitle().contains("Pass")) {
                assertEquals(OfferType.PASS, offer.getType());
            }
        }
    }
}