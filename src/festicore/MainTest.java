package festicore;

import festicore.infrastructure.AppState;
import festicore.infrastructure.JsonStorage;
import festicore.ui.AppCLI;

public class MainTest {
    public static void main(String[] args) {
        JsonStorage storage = new JsonStorage("festicore_data.json");
        AppState state;

        try {
            state = storage.load();
        } catch (Exception e) {
            state = new AppState();
        }

        // On lance le contrôleur CLI
        AppCLI cli = new AppCLI(state, storage);
        cli.start();
    }
}