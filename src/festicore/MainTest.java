package festicore;

import festicore.infrastructure.AppState;
import festicore.infrastructure.JsonStorage;
import festicore.users_history.User;
import java.util.UUID;

public class MainTest {
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Démarrage du test de sauvegarde...");

            // 1. Initialisation du stockage (le nom du fichier qu'on veut créer)
            JsonStorage storage = new JsonStorage("festicore_data.json");

            // 2. Création d'un état de l'application avec un utilisateur
            AppState state = new AppState();
            User testUser = new User(UUID.randomUUID(), "Geoffrey", "geoffrey@test.com", "0601020304");
            state.users.add(testUser);

            // 3. SAUVEGARDE
            System.out.println("💾 Sauvegarde en cours...");
            storage.save(state);
            System.out.println("✅ Sauvegarde réussie !");

            // 4. CHARGEMENT (Pour vérifier que ça marche dans les deux sens)
            System.out.println("🔄 Chargement du fichier pour vérification...");
            AppState loadedState = storage.load();

            if (!loadedState.users.isEmpty()) {
                System.out.println("📖 Utilisateur trouvé dans le fichier : " + loadedState.users.get(0).getFullName());
                System.out.println("⭐ TEST RÉUSSI !");
            }

        } catch (Exception e) {
            System.err.println("❌ Erreur pendant le test : " + e.getMessage());
            e.printStackTrace();
        }
    }
}