package festicore.users_history;
import festicore.sales.Reservation;
import festicore.enums.ActionType;

import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

// Represents a festival user and manages their personal data and activity logs

public class User {
    private UUID id;
    private String fullName;
    private String email;
    private String phone;
    private ActivityHistory history;
    private Credentials credentials;
    private List<Reservation> reservations;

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

    // The reservation to be added.
    public void addReservation(Reservation r) {
        this.reservations.add(r);

        //Instantiaties a new ActionsEvent with a "PURCHASE" type.
        ActionEvent event = new ActionEvent(ActionType.PURCHASE, "Achat réservation " + r.getId());

        //Persists the event into the user's activity log.
        this.history.record(event);
    }

    public boolean authenticate(String password) {
        if (this.credentials == null) return false;
        return this.credentials.checkPassword(password);
    }

    public Credentials getCredentials() {
        return credentials;
    }
    //Necessary for user security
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

