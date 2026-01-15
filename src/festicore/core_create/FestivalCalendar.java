package festicore.core_create;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.stream.Collectors;

/**
 * Manages the festival's concert schedule within a date range.
 * 
 * Validates that all concerts fall within the festival dates and provides
 * search functionality by date and stage name.
 */
public class FestivalCalendar {
    private LocalDate startDate;
    private LocalDate endDate;
    private List<Concert> concerts;

    /**
     * Creates a calendar for the festival date range.
     * 
     * @param startDate First day of the festival
     * @param endDate Last day of the festival
     */
    public FestivalCalendar(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.concerts = new ArrayList<>();
    }

    /**
     * Adds a concert to the schedule if it falls within festival dates.
     * 
     * @param concert The concert to add
     * @throws IllegalArgumentException if concert date is outside festival date range
     */
    public void addConcert(Concert concert) {
        LocalDate concertDate = concert.getStart().toLocalDate();

        if (concertDate.isBefore(startDate) || concertDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    " The concert by" + concert.getArtist().getName() +
                            " (" + concertDate + ") is outside the festival dates (" + startDate + " - " + endDate + ")"
            );
        }
        concerts.add(concert);
    }

    /**
     * Returns all concerts scheduled for a specific date.
     * 
     * @param date The date to search
     * @return List of concerts on that date, empty if none
     */
    public List<Concert> concertsOn(LocalDate date){
        return concerts.stream()
                .filter(c -> c.getStart().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }

    /**
     * Finds concerts matching both date and stage name.
     * 
     * Stage name comparison is case-insensitive.
     * 
     * @param date The date to search
     * @param stageName Stage name to filter by (case-insensitive)
     * @return List of matching concerts, empty if none found
     */
    public List<Concert> findConcerts(LocalDate date, String stageName) {
        return concerts.stream()
                .filter(c -> c.getStart().toLocalDate().equals(date))
                .filter(c -> c.getStage().getName().equalsIgnoreCase(stageName))
                .collect(Collectors.toList());
    }

    public List<Concert> getConcerts() {
        return concerts;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
}
