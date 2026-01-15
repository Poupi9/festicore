package festicore.infrastructure;

/**
 * Base class for all business exceptions in the FestiCore system.
 * 
 * Extends RuntimeException to allow unchecked exception handling. All domain
 * exceptions should extend this class for consistent error handling.
 */
public class FestiCoreException extends RuntimeException {
    /**
     * Creates a business exception with the specified message.
     * 
     * @param message Human-readable error message describing the business rule violation
     */
    public FestiCoreException(String message) {
        super(message);
    }
}