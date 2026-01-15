package festicore;

import festicore.infrastructure.AppState;
import festicore.infrastructure.JsonStorage;
import festicore.infrastructure.DataInitializer;
import festicore.ui.AppCLI;

public class MainTest {
    public static void main(String[] args) {
        JsonStorage storage = new JsonStorage("festicore_data.json");
        AppState state;

        try {
            state = storage.load();
            // Si le fichier n'existe pas ou est vide, on initialise les données
            if (state == null || (state.users.isEmpty() && state.concerts.isEmpty())) {
                state = new AppState();
                DataInitializer.bootstrap(state);
                storage.save(state);
            }
        } catch (Exception e) {
            state = new AppState();
            DataInitializer.bootstrap(state);
        }

        AppCLI cli = new AppCLI(state, storage);
        cli.start();
    }
}