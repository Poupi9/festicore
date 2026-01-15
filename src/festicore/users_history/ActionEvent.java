package festicore.users_history;

import java.time.LocalDateTime;
import java.util.UUID;
import festicore.enums.ActionType;

// Records what happened, when, and if it relates to a specific reservation.

public class ActionEvent {
    private LocalDateTime at;
    private ActionType type;
    private String summary;
    private UUID reservationId;
    private UUID id;



    // Short constructor for general actions (e.g., Login, Logout). No reservation
    public ActionEvent(ActionType type, String summary) {
        this(type, summary, null);
        this.id = UUID.randomUUID();
    }

    public ActionEvent() {}

    public ActionEvent(ActionType type, String summary, UUID reservationId) {
        this.at = LocalDateTime.now(); // L'heure est capturée à l'instant T
        this.type = type;
        this.summary = summary;
        this.reservationId = reservationId;
        this.id = UUID.randomUUID();
    }

    // Getters required for filtering.
    public LocalDateTime getAt() { return at; }
    public ActionType getType() { return type; }
    public String getSummary() { return summary; }
    public UUID getReservationId() { return reservationId; }
    public UUID getId() { return id;
    }
}