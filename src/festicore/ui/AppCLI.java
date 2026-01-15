package festicore.ui;

import festicore.infrastructure.AppState;
import festicore.infrastructure.JsonStorage;
import festicore.utility_locale.FormatService;
import festicore.users_history.User;
import festicore.sales.Reservation;
import festicore.offers.Offer;
import festicore.offers.Ticket; // Import nécessaire pour le filtrage --r
import festicore.core_create.Concert;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class AppCLI {
    private final Scanner scanner;
    private final AppState state;
    private final JsonStorage storage;
    private final FormatService formatter;
    private User currentUser = null;

    public AppCLI(AppState state, JsonStorage storage) {
        this.scanner = new Scanner(System.in);
        this.state = state;
        this.storage = storage;
        this.formatter = new FormatService();
    }

    // --- Helper pour lier une Offre à un Concert ---
    private String getConcertDetails(Offer o) {
        return state.concerts.stream()
                .filter(c -> c.getStart().equals(o.getStartTime()))
                .map(c -> c.getArtist().getName() + " @ " + c.getStage().getName())
                .findFirst()
                .orElse("Événement Multiple / Pass");
    }

    public void start() {
        System.out.println("🎸 BIENVENUE AU FESTICORE 🎸");
        boolean running = true;
        while (running) {
            System.out.print("\n[Statut: " + (currentUser == null ? "Visiteur" : currentUser.getFullName()) + "] > ");
            String command = scanner.nextLine().trim().toLowerCase();
            if (command.equals("exit") || command.equals("quit")) {
                running = false;
                save();
            } else {
                processCommand(command);
            }
        }
    }

    private void processCommand(String command) {
        switch (command) {
            case "--c": handleRegistration(); break;
            case "--i": handleLogin(); break;
            case "--a": handleMyReservations(); break;
            case "--r": handleSearchTickets(); break;
            case "--p": handleProgram(); break;
            case "--b": handleBuyTicket(); break;
            case "--h": handleHelp(); break;
            default: System.out.println("⚠️ Commande inconnue.");
        }
    }

    // --- 📝 [--c] & [--i] (Inchangés) ---
    private void handleRegistration() {
        System.out.println("\n--- 📝 INSCRIPTION ---");
        System.out.print("Nom : "); String name = scanner.nextLine();
        System.out.print("Email : "); String email = scanner.nextLine();
        System.out.print("Tel : "); String phone = scanner.nextLine();
        System.out.print("Password : "); String password = scanner.nextLine();
        state.users.add(new User(UUID.randomUUID(), name, email, phone, password));
        save();
        System.out.println("✅ Compte créé !");
    }

    private void handleLogin() {
        System.out.print("Email : "); String email = scanner.nextLine();
        System.out.print("Mot de passe : "); String password = scanner.nextLine();
        User found = state.users.stream().filter(u -> u.getEmail().equalsIgnoreCase(email)).findFirst().orElse(null);
        if (found != null && found.authenticate(password)) {
            this.currentUser = found;
            System.out.println("✅ Bonjour " + currentUser.getFullName() + " !");
        } else { System.out.println("❌ Erreur."); }
    }

    // --- 🎫 [--a] MES RÉSERVATIONS ---
    private void handleMyReservations() {
        if (currentUser == null) { System.out.println("❌ Connectez-vous."); return; }
        System.out.println("\n--- 🎫 VOS RÉSERVATIONS ---");
        if (currentUser.getReservations().isEmpty()) {
            System.out.println("Aucune réservation.");
        } else {
            for (Reservation r : currentUser.getReservations()) {
                Offer o = r.getOffer();
                // On affiche le Statut, le Titre, la Date formatée et les détails du concert
                System.out.println("- [" + r.getStatus() + "] " + o.getTitle() +
                        " | " + formatter.formatDate(o.getStartTime()) +
                        " | " + getConcertDetails(o));
            }
        }
    }

    // --- 🔍 [--r] RECHERCHE (Correction du filtre) ---
    private void handleSearchTickets() {
        System.out.print("Date (jj/mm/aaaa) : ");
        String dateStr = scanner.nextLine();
        try {
            LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            System.out.println("\n--- 🎟️ BILLETS POUR LE " + dateStr + " ---");
            state.offers.stream()
                    // On ne garde que les TICKETS (billets jour) et on exclut les PASS multi-jours
                    .filter(o -> o instanceof Ticket)
                    .filter(o -> o.getStartTime() != null && o.getStartTime().toLocalDate().equals(date))
                    .filter(Offer::isAvailable)
                    .forEach(o -> System.out.println("• " + o.getTitle() + " (" + o.getBasePrice() + ")"));
        } catch (Exception e) { System.out.println("❌ Date invalide."); }
    }

    // --- 📅 [--p] PROGRAMMATION (Format demandé) ---
    private void handleProgram() {
        System.out.println("\n--- 📅 PROGRAMMATION ---");
        state.concerts.forEach(c ->
                System.out.println("• " + formatter.formatDate(c.getStart()) + " | " + c.getArtist().getName() + " @ " + c.getStage().getName())
        );
    }

    // --- 🛒 [--b] ACHAT (Avec détails concert) ---
    private void handleBuyTicket() {
        if (currentUser == null) { System.out.println("❌ Connectez-vous."); return; }
        List<Offer> av = state.offers.stream().filter(Offer::isAvailable).toList();
        if (av.isEmpty()) { System.out.println("Plus de billets."); return; }

        for (int i = 0; i < av.size(); i++) {
            Offer o = av.get(i);
            // Affichage avec le concert lié
            System.out.println(i + ") " + o.getTitle() + " [" + o.getBasePrice() + "] -> " + getConcertDetails(o));
        }
        System.out.print("Choix : ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            Offer sel = av.get(choice);
            sel.reserveOne();
            Reservation res = new Reservation(currentUser, sel);
            currentUser.addReservation(res);
            save();
            System.out.println("✅ Achat réussi !");
        } catch (Exception e) { System.out.println("❌ Erreur."); }
    }

    private void handleHelp() {
        System.out.println("\n--c: Inscription | --i: Login | --a: Billets | --r: Recherche | --p: Programme | --b: Achat | exit");
    }

    private void save() {
        try { storage.save(state); } catch (Exception e) { System.err.println("❌ Erreur sauvegarde."); }
    }
}