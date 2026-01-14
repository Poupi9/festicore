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

    private final ActivityHistory history;
    private Credentials credentials;

    private final List<Reservation> reservations;

    public User(UUID id, String fullName, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.reservations = new ArrayList<>();
        this.history = new ActivityHistory();
    }

    // The reservation to be added.
    public void addReservation(Reservation r) {
        this.reservations.add(r);

        //Instantiaties a new ActionsEvent with a "PURCHASE" type.
        ActionEvent event = new ActionEvent(ActionType.PURCHASE, "Achat réservation " + r.getId());

        //Persists the event into the user's activity log.
        this.history.record(event);
    }

    public ActivityHistory getHistory() {
        return this.history;
    }
    //Required for identify in tests T01 and T02
    public String getEmail() {
        return email;
    }

    //Necessary for user security
    public void setCredentials(Credentials creds) {
        this.credentials = creds;
    }
}

