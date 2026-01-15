package festicore.infrastructure;

import java.io.IOException;

/**
 * Contract for application state persistence implementations.
 * 
 * Defines the interface for saving and loading AppState. Allows different
 * storage backends (JSON, database, etc.) to be swapped without changing
 * client code.
 */
public interface Storage {
    /**
     * Persists application state to storage.
     * 
     * @param state The application state to save
     * @throws IOException if persistence operation fails
     */
    void save(AppState state) throws IOException;
    
    /**
     * Loads application state from storage.
     * 
     * @return The loaded application state
     * @throws IOException if loading operation fails
     */
    AppState load() throws IOException;
}