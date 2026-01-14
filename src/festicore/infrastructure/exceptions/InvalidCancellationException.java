package festicore.infrastructure.exceptions;

//thrown when a cancellation requestion do not respect the festival's rules.

public class InvalidCancellationException extends FestiCoreException {
    public InvalidCancellationException(String message) {
        super(message);
    }
}