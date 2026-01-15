package festicore.business_logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import festicore.offers.ActivityOffer;
import festicore.enums.ActivityType; // Assure-toi d'avoir cet Enum ou mets null si pas utilisé
import festicore.utility_locale.Money;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

public class QuotaTest {

    @Test
    public void T05_shouldBlockPurchaseWhenQuotaExceeded() {
        // === 1. ARRANGE (Conditions Initiales) ===
        // "L'activité MeetGreet_01 est limitée à 100 places"
        int maxPlaces = 100;

        ActivityOffer meetGreet = new ActivityOffer(
                "MeetGreet_01",
                new Money(new BigDecimal("50.00")),
                maxPlaces,
                null, // ActivityType (null si tu n'as pas l'enum sous la main)
                LocalDateTime.of(2026, 6, 15, 14, 0),
                Duration.ofHours(1)
        );

        // Simulation : On vide le stock pour arriver à "placesRestantes = 0"
        System.out.println("Simulation : Vente de 100 billets...");
        for (int i = 0; i < maxPlaces; i++) {
            meetGreet.reserveOne();
        }

        // Vérification intermédiaire
        assertEquals(0, meetGreet.getQuotaRemaining(), "Le stock doit être à 0 avant le test critique");
        assertFalse(meetGreet.isAvailable(), "L'offre devrait être marquée comme indisponible");

        // === 2. ACT & ASSERT (Le Scénario) ===
        System.out.println("Tentative d'achat de la 101ème place...");

        // On s'attend à une exception car le stock est vide
        // Note: Ton code lance IllegalStateException. Si tu veux respecter la consigne "CapacityExceeded",
        // il faudra changer ton code dans Offer.java.
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            meetGreet.reserveOne(); // C'est ici que ça doit bloquer
        });

        // === 3. ASSERT (Résultats attendus) ===

        // "L'achat est bloqué" -> Prouvé par le catch de l'exception
        System.out.println("⛔ Exception attrapée : " + exception.getMessage());

        // "Le compteur reste à 0 (pas de valeur négative)"
        assertEquals(0, meetGreet.getQuotaRemaining(), "Le quota ne doit pas descendre en négatif (-1)");

        System.out.println("✅ Test T05 Validé : La sécurité des quotas fonctionne.");
    }
}
