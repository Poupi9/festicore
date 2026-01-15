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
            // Si le catalogue est vide, on le remplit une fois pour toutes
            if (state.offers.isEmpty()) {
                DataInitializer.bootstrap(state);
                storage.save(state); // On sauve tout de suite pour fixer les données
            }
        } catch (Exception e) {
            state = new AppState();
            DataInitializer.bootstrap(state);
        }

        // Lancement de TA console : ici, c'est TOI le chef.
        AppCLI cli = new AppCLI(state, storage);
        cli.start();
    }
}