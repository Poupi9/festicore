package festicore.business_logic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import festicore.offers.Offer;
import festicore.infrastructure.CapacityExceededException;
import festicore.offers.Ticket;

public class CapacityManager {
    private int maxVisitorsPerDay;
    // visitor already registered
    private Map<LocalDate, Integer> visitorsBookedPerDay;

    public CapacityManager() {
        this.visitorsBookedPerDay = new HashMap<>();
        this.maxVisitorsPerDay = 5000; // Limit festival per day
    }

    public void checkAndConsume(Offer offer, LocalDateTime when) throws CapacityExceededException {
        // Identify the days covered by the offer
        Set<LocalDate> daysToBook = getDaysForOffer(offer, when);

        //  Check the TOTAL capacity for each day
        for (LocalDate date : daysToBook) {
            int currentVisitors = visitorsBookedPerDay.getOrDefault(date, 0);
            if (currentVisitors >= maxVisitorsPerDay) {
                throw new CapacityExceededException("Festival is full on " + date + " (Max: " + maxVisitorsPerDay + ")");
            }
        }

        if (!offer.isAvailable()) {
            throw new CapacityExceededException("Offer '" + offer.getTitle() + "' is sold out.");
        }

        // consume global places
        for (LocalDate date : daysToBook) {
            int current = visitorsBookedPerDay.getOrDefault(date, 0);
            visitorsBookedPerDay.put(date, current + 1);
        }

        // consumes the quota of the offer
        try {
            offer.reserveOne(); // Décrémente le quota interne de l'offre
        } catch (Exception e) {
            // Si jamais reserveOne échoue (double sécurité), on doit annuler l'ajout global (Rollback)
            for (LocalDate date : daysToBook) {
                int current = visitorsBookedPerDay.get(date);
                visitorsBookedPerDay.put(date, current - 1);
            }
            throw new CapacityExceededException("Reservation failed internally.");
        }
    }

    public void release(Offer offer, LocalDateTime when) {
        offer.releaseOne(); // Remet le billet en vente

        Set<LocalDate> daysToRelease = getDaysForOffer(offer, when);

        for (LocalDate date : daysToRelease) {
            if (visitorsBookedPerDay.containsKey(date)) {
                int current = visitorsBookedPerDay.get(date);
                if (current > 0) {
                    visitorsBookedPerDay.put(date, current - 1);
                }
            }
        }
    }

    // for retrieving the relevant dates according to the type of offer
    private Set<LocalDate> getDaysForOffer(Offer offer, LocalDateTime fallbackDate) {
        Set<LocalDate> days = new HashSet<>();

        if (offer instanceof Ticket) {
            // A ticket has specific dates (ex: 3-day pass)
            Ticket ticket = (Ticket) offer;
            if (ticket.getValidDates() != null) {
                days.addAll(ticket.getValidDates());
            }
        } else {
            // For a single activity or pass; use the date provided or the start date
            LocalDate date = (offer.getStartTime() != null) ? offer.getStartTime().toLocalDate() : fallbackDate.toLocalDate();
            days.add(date);
        }
        return days;
    }
}