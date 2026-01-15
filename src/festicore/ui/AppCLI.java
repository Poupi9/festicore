package festicore.ui;

import festicore.infrastructure.AppState;
import festicore.infrastructure.JsonStorage;
import festicore.utility_locale.FormatService;
import festicore.users_history.User;
import festicore.sales.Reservation;
import festicore.offers.Offer;
import festicore.offers.Ticket;
import festicore.core_create.Concert;
import festicore.business_logic.PricingService;
import festicore.business_logic.PricingContext;
import festicore.utility_locale.Money;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Currency;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import java.io.IOException;

/**
 * Command-line interface for the FestiCore festival management system.
 * 
 * Provides an interactive text-based interface for user registration, authentication,
 * offer browsing with dynamic pricing, and reservation management. All state changes
 * are automatically persisted to JSON storage.
 */
public class AppCLI {
    private final Scanner scanner;
    private final AppState state;
    private final JsonStorage storage;
    private final FormatService formatter;
    private final PricingService pricingService;
    private Currency preferredCurrency = Currency.getInstance("EUR");
    private User currentUser = null;

    /**
     * Initializes the CLI with application state and storage services.
     * 
     * Creates internal services (formatting, pricing) and prepares the scanner
     * for user input processing.
     * 
     * @param state The application state containing users, offers, reservations, and concerts
     * @param storage The storage service for persisting state to JSON
     */
    public AppCLI(AppState state, JsonStorage storage) {
        this.scanner = new Scanner(System.in);
        this.state = state;
        this.storage = storage;
        this.formatter = new FormatService();
        this.pricingService = new PricingService();
    }

    private String getConcertDetails(Offer o) {
        return state.concerts.stream()
                .filter(c -> c.getStart().equals(o.getStartTime()))
                .map(c -> c.getArtist().getName() + " @ " + c.getStage().getName())
                .findFirst()
                .orElse("Pass Multi-jours");
    }

    public void start() {
        System.out.println("🎸 BIENVENUE AU FESTICORE 🎸");
        boolean running = true;
        while (running) {
            String status = (currentUser == null) ? "Visiteur" : currentUser.getFullName();
            System.out.print("\n[Statut: " + status + "] (Tapez --h pour l'aide) > ");
            String cmd = scanner.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "--i" -> handleRegister();
                case "--c" -> handleLogin();
                case "--a" -> handleMyReservations();
                case "--r" -> handleSearch();
                case "--p" -> handleShowProgram();
                case "--b" -> handleBuyTicket();
                case "exit" -> running = false;
                case "--h" -> handleHelp();
                default -> System.out.println("⚠️ Commande inconnue.");
            }
        }
    }

    private void handleRegister() {
        System.out.println("\n--- 📝 CRÉATION DE COMPTE ---");
        System.out.print("Nom complet : "); String name = scanner.nextLine();
        System.out.print("Email : "); String email = scanner.nextLine();
        System.out.print("Téléphone : "); String phone = scanner.nextLine();
        System.out.print("Mot de passe : "); String password = scanner.nextLine();

        User newUser = new User(UUID.randomUUID(), name, email, phone, password);
        state.users.add(newUser);
        save();
        System.out.println("✅ Compte créé ! Connectez-vous avec --i.");
    }

    private void handleLogin() {
        System.out.print("Email : ");
        String emailInput = scanner.nextLine().trim();
        System.out.print("Mot de passe : ");
        String passwordInput = scanner.nextLine().trim();

        User found = state.users.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(emailInput))
                .findFirst()
                .orElse(null);

        if (found != null && found.authenticate(passwordInput)) {
            this.currentUser = found;
            System.out.println("✅ Bonjour " + currentUser.getFullName() + " !");
        } else {
            System.out.println("❌ Email ou mot de passe incorrect.");
        }
    }

    private void handleMyReservations() {
        if (currentUser == null) { System.out.println("❌ Veuillez vous connecter."); return; }

        System.out.println("\n--- 🎫 VOS RÉSERVATIONS ---");
        List<Reservation> res = currentUser.getReservations();
        if (res.isEmpty()) {
            System.out.println("Vous n'avez aucune réservation.");
        } else {
            res.forEach(r -> {
                Offer o = r.getOffer();
                System.out.println("- [" + r.getStatus() + "] " + o.getTitle() + " | " + getConcertDetails(o));
            });
        }
    }

    private void handleSearch() {
        System.out.print("Entrez une date (jj/mm/aaaa) : ");
        String dateStr = scanner.nextLine();
        try {
            LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            System.out.println("\n--- 🎟️ BILLETS POUR LE " + dateStr + " ---");
            state.offers.stream()
                    .filter(o -> o instanceof Ticket)
                    .filter(o -> o.getStartTime() != null && o.getStartTime().toLocalDate().equals(date))
                    .filter(Offer::isAvailable)
                    .forEach(o -> System.out.println("• " + o.getTitle() + " (" + o.getBasePrice() + ") -> " + getConcertDetails(o)));
        } catch (Exception e) {
            System.out.println("❌ Format de date invalide (jj/mm/aaaa).");
        }
    }

    private void handleShowProgram() {
        System.out.println("\n--- 📅 PROGRAMMATION DU FESTIVAL ---");
        state.concerts.forEach(c ->
                System.out.println("• " + formatter.formatDate(c.getStart()) + " | " + c.getArtist().getName() + " @ " + c.getStage().getName())
        );
    }

    private void handleBuyTicket() {
        if (currentUser == null) { System.out.println("❌ Connectez-vous d'abord."); return; }

        List<Offer> av = state.offers.stream().filter(Offer::isAvailable).toList();
        if (av.isEmpty()) { System.out.println("Plus de billets disponibles."); return; }

        PricingContext context = new PricingContext(LocalDateTime.now(), currentUser);
        System.out.println("\n--- 🛒 ACHAT (Tarifs personnalisés) ---");

        for (int i = 0; i < av.size(); i++) {
            Offer o = av.get(i);
            Money realPrice = pricingService.computePrice(o, context);
            System.out.println(i + ") " + o.getTitle() + " [" + realPrice + "] -> " + getConcertDetails(o));
        }

        System.out.print("Votre choix : ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            Offer sel = av.get(choice);
            sel.reserveOne();
            Reservation res = new Reservation(currentUser, sel);
            currentUser.addReservation(res);
            save();
            System.out.println("✅ Achat réussi !");
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'achat.");
        }
    }

    private void handleHelp() {
        System.out.println("\n--- AIDE COMMANDES ---");
        System.out.println("--i : Inscription");
        System.out.println("--c : Connexion");
        System.out.println("--a : Voir mes billets");
        System.out.println("--r : Chercher par date");
        System.out.println("--p : Voir le programme");
        System.out.println("--b : Acheter un billet");
        System.out.println("exit : Quitter");
    }

    private void save() {
        try { storage.save(state); } catch (IOException e) { System.err.println("❌ Erreur sauvegarde."); }
    }
}