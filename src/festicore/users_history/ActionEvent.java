package festicore.users_history;

import java.time.LocalDateTime;
import java.util.UUID;
import festicore.enums.ActionType;

/**
 * Records a user action event with timestamp and optional reservation link.
 * 
 * Represents a single entry in the user's activity log. Automatically captures
 * the current timestamp when created. Used for audit trails and activity tracking.
 */
public class ActionEvent {
    private LocalDateTime at;
    private ActionType type;
    private String summary;
    private UUID reservationId;
    private UUID id;

    /**
     * Creates an action event for general actions without reservation link.
     * 
     * Used for login, logout, search, and other non-purchase actions.
     * Automatically generates a unique ID and captures current timestamp.
     * 
     * @param type The type of action performed
     * @param summary Human-readable description of the action
     */
    public ActionEvent(ActionType type, String summary) {
        this(type, summary, null);
        this.id = UUID.randomUUID();
    }

    public ActionEvent() {}

    /**
     * Creates an action event with optional reservation reference.
     * 
     * Used for purchase and cancellation events that are linked to a specific
     * reservation. Automatically generates a unique ID and captures current timestamp.
     * 
     * @param type The type of action performed
     * @param summary Human-readable description of the action
     * @param reservationId Optional UUID of the related reservation, null for general actions
     */
    public ActionEvent(ActionType type, String summary, UUID reservationId) {
        this.at = LocalDateTime.now();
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