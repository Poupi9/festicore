package festicore.core_create;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class FestivalCalendar {
    private LocalDate startDate;
    private LocalDate endDate;
    private List<Concert> concerts;
    public  FestivalCalendar(LocalDate startDate, LocalDate endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.concerts = new ArrayList<>();
    }

    public void addConcert(Concert concert) {
        LocalDate concertDate = concert.getStart().toLocalDate();

        // Vérification propre
        if (concertDate.isBefore(startDate) || concertDate.isAfter(endDate)) {
            // ON LÈVE UNE EXCEPTION, on n'affiche pas juste un message
            throw new IllegalArgumentException(
                    " The concert by" + concert.getArtist().getName() +
                            " (" + concertDate + ") is outside the festival dates (" + startDate + " - " + endDate + ")"
            );
        }
        concerts.add(concert);
    }

    public List<Concert> concertsOn(LocalDate date){
        return concerts.stream()
                .filter(c -> c.getStart().toLocalDate().equals(date))
                .collect(Collectors.toList());
    }

    public List<Concert> findConcerts(LocalDate date, String stageName) {
        return concerts.stream()
                .filter(c -> c.getStart().toLocalDate().equals(date)) // Filtre 1 : La Date
                .filter(c -> c.getStage().getName().equalsIgnoreCase(stageName)) // Filtre 2 : La Scène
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
