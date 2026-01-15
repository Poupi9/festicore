package festicore.core_create;
import java.util.UUID;

/**
 * Represents a performing artist with popularity score.
 */
public class Artist {
    private UUID id;
    private String name;
    private int popularityScore;

    /**
     * Creates an artist with name and popularity score.
     * 
     * Automatically generates a unique ID.
     * 
     * @param name Artist's name
     * @param popularityScore Popularity rating (used for pricing algorithms)
     */
    public Artist(String name, int popularityScore) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.popularityScore = popularityScore;
    }

    public UUID getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getPopularityScore() {
        return popularityScore;
    }

    @Override
    public String toString() {
        return name + " (Popularity: " + popularityScore + ")";
    }
}

