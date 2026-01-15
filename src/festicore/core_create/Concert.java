package festicore.core_create;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.UUID;

/**
 * Represents a scheduled concert with artist, stage, and timing.
 */
public class Concert {
    private UUID id;
    private LocalDateTime start;
    private Duration duration;

    private Artist artist;
    private Stage stage;

    /**
     * Creates a concert with scheduling information.
     * 
     * Automatically generates a unique ID.
     * 
     * @param start Start date and time of the concert
     * @param duration Duration of the concert
     * @param artist The performing artist
     * @param stage The stage where the concert takes place
     */
    public Concert(LocalDateTime start, Duration duration, Artist artist, Stage stage) {
        this.id = UUID.randomUUID();
        this.start = start;
        this.duration = duration;
        this.artist = artist;
        this.stage = stage;
    }

    public Concert() {}

    public UUID getId() {
        return id;
    }
    public LocalDateTime getStart() {
        return start;
    }
    public Duration getDuration() {
        return duration;
    }
    public Artist getArtist() {
        return artist;
    }
    public Stage getStage() {
        return stage;
    }

    @Override
    public String toString() {
        return "Concert: " + artist.getName() + " sur " + stage.getName() + " à " + start;
    }

    public static class Catalog {
    }
}
