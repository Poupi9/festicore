package festicore.infrastructure;

//ase class for all business exceptions in the FestiCore system

public class FestiCoreException extends RuntimeException {
    public FestiCoreException(String message) {
        super(message);
    }
}