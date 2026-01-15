package festicore.infrastructure;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;

/**
 * JSON-based persistence implementation for application state.
 * 
 * Serializes AppState to JSON file with pretty-printing enabled. Automatically
 * handles LocalDateTime serialization via JavaTimeModule. Returns empty AppState
 * if file doesn't exist (graceful initialization).
 */
public class JsonStorage implements Storage{
    private final String filePath;
    private final ObjectMapper mapper;

    /**
     * Creates a JSON storage instance configured for the specified file path.
     * 
     * Initializes ObjectMapper with pretty-printing and JavaTimeModule for
     * LocalDateTime support.
     * 
     * @param filePath Path to the JSON file for persistence
     */
    public JsonStorage(String filePath) {
        this.filePath = filePath;
        this.mapper = new ObjectMapper();

        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);

        this.mapper.registerModule(new JavaTimeModule());
    }

    /**
     * Saves application state to JSON file.
     * 
     * @param state The application state to persist
     * @throws IOException if file write fails (permissions, disk full, etc.)
     */
    @Override
    public void save(AppState state) throws IOException {
        mapper.writeValue(new File(filePath), state);
    }

    /**
     * Loads application state from JSON file.
     * 
     * Returns an empty AppState if the file doesn't exist, allowing graceful
     * initialization on first run.
     * 
     * @return The loaded application state, or empty AppState if file doesn't exist
     * @throws IOException if file read fails (corrupted JSON, permissions, etc.)
     */
    @Override
    public AppState load() throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new AppState();
        }
        return mapper.readValue(file, AppState.class);
    }
}
