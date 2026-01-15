package festicore.users_history;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the collection of user activity events for audit and tracking.
 * 
 * Maintains an immutable list of all user actions (purchases, logins, searches).
 * Provides filtering capabilities and ensures data encapsulation by returning
 * copies of the internal list.
 */
public class ActivityHistory {
    private List<ActionEvent> events;

    public ActivityHistory() {
        this.events = new ArrayList<>();
    }

    /**
     * Records a new activity event in the user's history.
     * 
     * Null events are silently ignored to prevent corruption of the audit trail.
     * 
     * @param e The action event to record
     */
    public void record(ActionEvent e) {
        if (e != null) {
            this.events.add(e);
        }
    }

    /**
     * Filters the activity history based on search criteria.
     * 
     * Applies multiple filters: action type, start date, and end date. Null criteria
     * in the query are ignored (acts as wildcard). Returns a new immutable list.
     * 
     * @param query Search criteria containing filters (type, date range)
     * @return New list containing only matching events, empty if no matches
     */
    public List<ActionEvent> search(HistoryQuery query) {
        return events.stream()
                .filter(e -> query.getTypeFilter() == null ||
                        e.getType() == query.getTypeFilter())
                .filter(e -> query.getStartDate() == null ||
                        !e.getAt().isBefore(query.getStartDate()))
                .filter(e -> query.getEndDate() == null ||
                        !e.getAt().isAfter(query.getEndDate()))
                .toList();
    }

    /**
     * Returns a defensive copy of all events to prevent external modification.
     * 
     * @return New list containing all events, safe from external mutations
     */
    public List<ActionEvent> getEvents() {
        return new ArrayList<>(this.events);
    }
}