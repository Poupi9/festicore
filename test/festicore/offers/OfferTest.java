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
        // === 1. ARRANGE & ACT (Création et Ajout dans une liste générique) ===

        // Consigne : "Création d'une liste générique"
        // On utilise l'interface List (polymorphisme de collection)
        List<Offer> panier = new ArrayList<>();

        // Préparation des objets
        Ticket ticket = new Ticket("Ticket Test", new Money(new BigDecimal("50")), 100, TicketKind.DAY, new HashSet<>(Set.of(LocalDate.now())));
        Pass pass = new Pass("Pass Test", new Money(new BigDecimal("150")), 50, PassKind.THREE_DAYS, AccessLevel.VIP, LocalDateTime.now());

        // Consigne : "Ajout d'un objet Ticket et d'un objet Pass"
        panier.add(ticket);
        panier.add(pass);

        // === 3. ASSERT (Vérification par itération) ===

        // Consigne : "La liste accepte les deux objets"
        assertEquals(2, panier.size(), "Le panier doit contenir 2 offres différentes");

        // Consigne : "Itération pour afficher le type spécifique"
        System.out.println("--- Test T12 : Affichage Polymorphique ---");

        for (Offer offer : panier) {
            // Le système doit être capable de retrouver le type réel
            System.out.println("Offre : " + offer.getTitle() + " -> Type : " + offer.getType());

            // Vérification dynamique
            if (offer.getTitle().contains("Ticket")) {
                assertEquals(OfferType.TICKET, offer.getType());
            } else if (offer.getTitle().contains("Pass")) {
                assertEquals(OfferType.PASS, offer.getType());
            }
        }
    }
}