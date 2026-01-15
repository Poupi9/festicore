package festicore.users_history;
import festicore.sales.Reservation;
import festicore.enums.ActionType;

import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a festival user and manages their personal data and activity logs.
 * 
 * Maintains user identity, authentication credentials, reservation history,
 * and automatically logs all user actions (purchases, logins, etc.) for audit purposes.
 */
public class User {
    private UUID id;
    private String fullName;
    private String email;
    private String phone;
    private ActivityHistory history;
    private Credentials credentials;
    private List<Reservation> reservations;

    /**
     * Creates a new user account with personal information and authentication.
     * 
     * Initializes empty reservation list and activity history. Credentials are
     * automatically created from the provided email and password.
     * 
     * @param id Unique identifier for the user
     * @param fullName User's full name
     * @param email User's email address (used as login)
     * @param phone User's phone number
     * @param password Plain text password (will be hashed in credentials)
     */
    public User(UUID id, String fullName, String email, String phone,String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.reservations = new ArrayList<>();
        this.history = new ActivityHistory();
        this.credentials = new Credentials(email, password);
    }

    public User() {}

    /**
     * Registers a new reservation and automatically logs the purchase event.
     * 
     * Adds the reservation to the user's list and creates an audit trail entry
     * in the activity history for tracking purposes.
     * 
     * @param r The reservation to be added
     */
    public void addReservation(Reservation r) {
        this.reservations.add(r);

        ActionEvent event = new ActionEvent(ActionType.PURCHASE, "Achat réservation " + r.getId());

        this.history.record(event);
    }

    /**
     * Verifies user authentication credentials.
     * 
     * Compares the provided password against the stored hash. Returns false
     * if credentials are not initialized.
     * 
     * @param password Plain text password to verify
     * @return true if password matches, false otherwise
     */
    public boolean authenticate(String password) {
        if (this.credentials == null) return false;
        return this.credentials.checkPassword(password);
    }

    public Credentials getCredentials() {
        return credentials;
    }

    /**
     * Updates user credentials, typically used during password reset or security updates.
     * 
     * @param credentials New credentials object containing updated login/password hash
     */
    public void setCredentials(Credentials credentials) {
        this.credentials = credentials;
    }

    public UUID getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<Reservation> getReservations() { return reservations; }
    public ActivityHistory getHistory() { return history; }

    public void setId(UUID id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setHistory(ActivityHistory history) { this.history = history; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }


}

