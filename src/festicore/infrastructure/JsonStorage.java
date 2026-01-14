package festicore.infrastructure;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File; // bridge between the computer and java
import java.io.IOException;

//Service responsible for the persistence of the AppState in JSON format.

public class JsonStorage implements Storage{
    private final String filePath;
    private final ObjectMapper mapper;

    public JsonStorage(String filePath) {
        this.filePath = filePath;
        this.mapper = new ObjectMapper();

        // enables pretty-printing for the output file for human readability
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);

        // only for LocalDateTime
        this.mapper.registerModule(new JavaTimeModule());
    }

    @Override
    public void save(AppState state) throws IOException {
        mapper.writeValue(new File(filePath), state);
    }

    @Override
    public AppState load() throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new AppState(); // return an empty status if the file does not exist
        }
        return mapper.readValue(file, AppState.class);
    }
}
