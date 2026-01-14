package festicore.infrastructure.exceptions;

//ase class for all business exceptions in the FestiCore system

public abstract class FestiCoreException extends Exception {
    public FestiCoreException(String message) {
        super(message);
    }
}