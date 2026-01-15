package festicore.core_create;
import java.util.UUID;

/**
 * Represents a festival stage with capacity limit.
 */
public class Stage {
    private UUID id;
    private String name;
    private int maxSpectators;

    /**
     * Creates a stage with name and capacity.
     * 
     * Automatically generates a unique ID.
     * 
     * @param name Stage name
     * @param maxSpectators Maximum number of spectators allowed
     */
    public Stage(String name, int maxSpectators) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.maxSpectators = maxSpectators;
    }


    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxSpectators() {
        return maxSpectators;
    }

    @Override
    public String toString() {
        return name + " (Capacity: " + maxSpectators + ")";
    }
}
