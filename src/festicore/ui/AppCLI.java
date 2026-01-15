package festicore.ui;

import festicore.infrastructure.AppState;
import festicore.infrastructure.JsonStorage;
import festicore.utility_locale.FormatService;
import festicore.users_history.User;
import java.util.Scanner;
import java.util.UUID;

public class AppCLI {
    private final Scanner scanner;
    private final AppState state;
    private final JsonStorage storage;
    private final FormatService formatter;
    private User currentUser = null; // Pour savoir qui est connecté

    public AppCLI(AppState state, JsonStorage storage) {
        this.scanner = new Scanner(System.in);
        this.state = state;
        this.storage = storage;
        this.formatter = new FormatService();
    }

    public void start() {
        System.out.println("🎸 BIENVENUE AU FESTICORE 🎸");
        boolean running = true;
        while (running) {
            showMenu();
            String command = scanner.nextLine().trim().toLowerCase();
            if (command.equals("exit")) {
                running = false;
            } else {
                processCommand(command);
            }
        }
    }

    //different command
    private void processCommand(String command) {
        switch (command) {
            case "--c": handleRegistration(); break;
            case "--i": handleLogin(); break;
            case "--p": handleProgram(); break;
            default: System.out.println("⚠️ Commande inconnue.");
        }
    }

    // how commands work

    private void handleRegistration() {
        System.out.println("\n--- 📝 INSCRIPTION ---");
        System.out.print("Nom : "); String name = scanner.nextLine();
        System.out.print("Email : "); String email = scanner.nextLine();
        System.out.print("Tel : "); String phone = scanner.nextLine();
        System.out.print("Passeword : "); String password = scanner.nextLine();


        User u = new User(UUID.randomUUID(), name, email, phone, password);
        state.users.add(u);
        save();
        System.out.println("✅ Compte créé !");
    }

    private void handleLogin() {
        System.out.print("\nEntrez votre email pour vous connecter : ");
        String email = scanner.nextLine();
        // On cherche l'utilisateur dans la liste
        this.currentUser = state.users.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);

        if (currentUser != null) {
            System.out.println("Welcome back, " + currentUser.getFullName() + " !");
        } else {
            System.out.println("❌ Utilisateur introuvable.");
        }
    }

    private void handleProgram() {
        System.out.println("\n--- 📅 PROGRAMMATION ---");
        state.concerts.forEach(c -> System.out.println("• " + formatter.formatDate(c.getStart()) + " : " + c.getArtist().getName()));
    }

    private void showMenu() {
        String status = (currentUser == null) ? "Non connecté" : "Connecté en tant que: " + currentUser.getFullName();
        System.out.println("\n[Statut: " + status + "]");
        System.out.println("Options: --c (Inscrire) | --i (Connecter) | --p (Programme) | exit");
    }

    private void save() {
        try { storage.save(state); } catch (Exception e) { System.err.println("Erreur sauvegarde."); }
    }
}