package festicore.infrastructure;

import festicore.core_create.*;
import festicore.offers.*;
import festicore.utility_locale.Money;
import festicore.enums.TicketKind;
import java.math.BigDecimal;
import java.time.*;
import java.util.Set;

public class DataInitializer {
    public static void bootstrap(AppState state) {
        // --- 1. LES SCÈNES (Les lieux) ---
        Stage mainStage = new Stage("Main Stage", 5000);
        Stage club = new Stage("The Club", 500);

        // --- 2. LA PROGRAMMATION (Les concerts) ---
        // On crée un festival sur 3 jours
        state.concerts.add(new Concert(LocalDateTime.of(2025, 7, 15, 20, 0), Duration.ofHours(2), new Artist("Daft Punk", 100), mainStage));
        state.concerts.add(new Concert(LocalDateTime.of(2025, 7, 16, 21, 0), Duration.ofHours(1), new Artist("Justice", 90), mainStage));
        state.concerts.add(new Concert(LocalDateTime.of(2025, 7, 17, 23, 0), Duration.ofHours(2), new Artist("Phoenix", 85), mainStage));

        // --- 3. LE CATALOGUE (Les billets) ---
        // Pass 1 jour
        state.offers.add(new Ticket("Pass Jour 1", new Money(new BigDecimal("70.0")), 200, TicketKind.DAY, Set.of(LocalDate.of(2025, 7, 15))));
        state.offers.add(new Ticket("Pass Jour 2", new Money(new BigDecimal("70.0")), 200, TicketKind.DAY, Set.of(LocalDate.of(2025, 7, 16))));

        // Pass 3 jours
        state.offers.add(new Pass("Pass 3 Jours VIP", new Money(new BigDecimal("200.0")), 50, null, null, LocalDateTime.of(2025, 7, 15, 10, 0)));

        System.out.println("✅ Festival configuré : 3 Concerts et 3 Offres ajoutés au catalogue.");
    }
}