package festicore.core_create;
import java.util.UUID;

public class Artist {
    private UUID id;
    private String name;
    private int popularityScore;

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

