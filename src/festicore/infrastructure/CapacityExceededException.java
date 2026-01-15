package festicore.infrastructure;

/**
 * Thrown when capacity limits are exceeded (festival full, offer sold out).
 * 
 * Used when attempting to reserve an offer that has no remaining quota, or
 * when the festival's daily visitor limit is reached.
 */
public class CapacityExceededException extends FestiCoreException {
    /**
     * Creates a capacity exceeded exception with the specified message.
     * 
     * @param message Description of the capacity limit that was exceeded
     */
    public CapacityExceededException(String message) {
        super(message);
    }
}
