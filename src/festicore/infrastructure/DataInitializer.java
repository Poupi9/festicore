package festicore.infrastructure;

import festicore.core_create.*;
import festicore.offers.*;
import festicore.utility_locale.Money;
import festicore.enums.TicketKind;
import java.math.BigDecimal;
import java.time.*;
import java.util.Set;

/**
 * Initializes application with sample data for testing and demonstration.
 * 
 * Creates a festival with stages, concerts, and offers. Used to bootstrap
 * the application when no persisted data exists.
 */
public class DataInitializer {
    /**
     * Populates application state with sample festival data.
     * 
     * Creates 2 stages, 3 concerts, and 3 offers (2 tickets + 1 pass) for
     * a 3-day festival scenario.
     * 
     * @param state The application state to populate
     */
    public static void bootstrap(AppState state) {
        Stage mainStage = new Stage("Main Stage", 5000);
        Stage club = new Stage("The Club", 500);

        state.concerts.add(new Concert(LocalDateTime.of(2025, 7, 15, 20, 0), Duration.ofHours(2), new Artist("Daft Punk", 100), mainStage));
        state.concerts.add(new Concert(LocalDateTime.of(2025, 7, 16, 21, 0), Duration.ofHours(1), new Artist("Justice", 90), mainStage));
        state.concerts.add(new Concert(LocalDateTime.of(2025, 7, 17, 23, 0), Duration.ofHours(2), new Artist("Phoenix", 85), mainStage));

        state.offers.add(new Ticket("Pass Jour 1", new Money(new BigDecimal("70.0")), 200, TicketKind.DAY, Set.of(LocalDate.of(2025, 7, 15))));
        state.offers.add(new Ticket("Pass Jour 2", new Money(new BigDecimal("70.0")), 200, TicketKind.DAY, Set.of(LocalDate.of(2025, 7, 16))));

        state.offers.add(new Pass("Pass 3 Jours VIP", new Money(new BigDecimal("200.0")), 50, null, null, LocalDateTime.of(2025, 7, 15, 10, 0)));

        System.out.println("✅ Festival configuré : 3 Concerts et 3 Offres ajoutés au catalogue.");
    }
}