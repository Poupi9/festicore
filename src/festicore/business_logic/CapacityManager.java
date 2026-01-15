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

/**
 * Manages festival-wide capacity limits and offer quota consumption.
 */
public class CapacityManager {
    private int maxVisitorsPerDay;
    private Map<LocalDate, Integer> visitorsBookedPerDay;

    /**
     * Creates capacity manager with default daily limit of 5000 visitors.
     */
    public CapacityManager() {
        this.visitorsBookedPerDay = new HashMap<>();
        this.maxVisitorsPerDay = 5000;
    }

    /**
     * Validates capacity and reserves offer quota atomically.
     * 
     * Checks both daily visitor limit and offer availability. If offer reservation
     * fails, rolls back daily visitor increments to maintain consistency.
     * 
     * @param offer The offer to reserve
     * @param when Reservation timestamp (used for date calculation)
     * @throws CapacityExceededException if daily limit reached or offer sold out
     */
    public void checkAndConsume(Offer offer, LocalDateTime when) throws CapacityExceededException {
        Set<LocalDate> daysToBook = getDaysForOffer(offer, when);

        for (LocalDate date : daysToBook) {
            int currentVisitors = visitorsBookedPerDay.getOrDefault(date, 0);
            if (currentVisitors >= maxVisitorsPerDay) {
                throw new CapacityExceededException("Festival is full on " + date + " (Max: " + maxVisitorsPerDay + ")");
            }
        }

        if (!offer.isAvailable()) {
            throw new CapacityExceededException("Offer '" + offer.getTitle() + "' is sold out.");
        }

        for (LocalDate date : daysToBook) {
            int current = visitorsBookedPerDay.getOrDefault(date, 0);
            visitorsBookedPerDay.put(date, current + 1);
        }

        try {
            offer.reserveOne();
        } catch (Exception e) {
            for (LocalDate date : daysToBook) {
                int current = visitorsBookedPerDay.get(date);
                visitorsBookedPerDay.put(date, current - 1);
            }
            throw new CapacityExceededException("Reservation failed internally.");
        }
    }

    /**
     * Releases offer quota and decrements daily visitor count.
     * 
     * Used during cancellations to restore capacity. Handles multi-day tickets
     * by releasing capacity for all valid dates.
     * 
     * @param offer The offer being released
     * @param when Release timestamp (used for date calculation)
     */
    public void release(Offer offer, LocalDateTime when) {
        offer.releaseOne();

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

    private Set<LocalDate> getDaysForOffer(Offer offer, LocalDateTime fallbackDate) {
        Set<LocalDate> days = new HashSet<>();

        if (offer instanceof Ticket) {
            Ticket ticket = (Ticket) offer;
            if (ticket.getValidDates() != null) {
                days.addAll(ticket.getValidDates());
            }
        } else {
            LocalDate date = (offer.getStartTime() != null) ? offer.getStartTime().toLocalDate() : fallbackDate.toLocalDate();
            days.add(date);
        }
        return days;
    }
}