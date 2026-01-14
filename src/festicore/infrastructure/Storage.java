package festicore.infrastructure;

import java.io.IOException;

//Contract for JsonStorage

public interface Storage {
    void save(AppState state) throws IOException;
    AppState load() throws IOException;
}