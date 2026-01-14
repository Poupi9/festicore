package festicore.business_logic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

import festicore.offers.Offer;
import festicore.enums.*;

public class CapacityManager {
    private int maxVisitorsPerDay;
    // Map : Date -> Nombre de visiteurs déjà inscrits
    private Map<LocalDate, Integer> visitorsBookedPerDay;

    public CapacityManager() {
        this.visitorsBookedPerDay = new HashMap<>();
        this.maxVisitorsPerDay = 5000; // Limite globale du festival par jour
    }

    /**
     * Vérifie la capacité globale ET la capacité de l'offre.
     * Si tout est bon, consomme la place.
     */
    public void checkAndConsume(Offer offer, LocalDateTime when) throws CapacityExceededException {
        // 1. Identifier les jours concernés par l'offre
        Set<LocalDate> daysToBook = getDaysForOffer(offer, when);

        // 2. Vérifier la capacité GLOBALE pour chaque jour
        for (LocalDate date : daysToBook) {
            int currentVisitors = visitorsBookedPerDay.getOrDefault(date, 0);
            if (currentVisitors >= maxVisitorsPerDay) {
                throw new CapacityExceededException("Festival is full on " + date + " (Max: " + maxVisitorsPerDay + ")");
            }
        }

        // 3. Vérifier la capacité de l'OFFRE (Quota spécifique)
        if (!offer.isAvailable()) {
            // Tu peux utiliser ton exception SoldOutException ici si tu l'as
            throw new CapacityExceededException("Offer '" + offer.getTitle() + "' is sold out.");
        }

        // --- SI ON ARRIVE ICI, C'EST QUE TOUT EST BON ---

        // 4. On consomme les places globales
        for (LocalDate date : daysToBook) {
            int current = visitorsBookedPerDay.getOrDefault(date, 0);
            visitorsBookedPerDay.put(date, current + 1);
        }

        // 5. On consomme le quota de l'offre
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

    /**
     * Libère les places (en cas d'annulation).
     */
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

    // Helper pour récupérer les dates concernées selon le type d'offre
    private Set<LocalDate> getDaysForOffer(Offer offer, LocalDateTime fallbackDate) {
        Set<LocalDate> days = new HashSet<>();

        if (offer instanceof Ticket) {
            // Un ticket a des dates précises (ex: Pass 3 jours)
            Ticket ticket = (Ticket) offer;
            if (ticket.getValidDates() != null) {
                days.addAll(ticket.getValidDates());
            }
        } else {
            // Pour une activité ou un pass simple, on se base sur la date fournie ou le début
            LocalDate date = (offer.getStartTime() != null) ? offer.getStartTime().toLocalDate() : fallbackDate.toLocalDate();
            days.add(date);
        }
        return days;
    }
}