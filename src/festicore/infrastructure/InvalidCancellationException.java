package festicore.infrastructure;

/**
 * Thrown when a cancellation request violates festival business rules.
 * 
 * Typically raised when attempting to cancel less than 24 hours before
 * the event start time, which is forbidden by policy.
 */
public class InvalidCancellationException extends FestiCoreException {
    /**
     * Creates an invalid cancellation exception with the specified message.
     * 
     * @param message Description of why the cancellation is invalid
     */
    public InvalidCancellationException(String message) {
        super(message);
    }
}