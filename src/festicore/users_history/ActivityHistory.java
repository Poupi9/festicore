package festicore.users_history;

import java.util.ArrayList;
import java.util.List;

// Manage the collection of the event of a user.

public class ActivityHistory {
    // Internal list sotring all event associated with a user (encapsulation)
    private List<ActionEvent> events;

    public ActivityHistory() {
        this.events = new ArrayList<>();
    }


    // Appends a new event to the history.
    public void record(ActionEvent e) {
        if (e != null) {
            this.events.add(e);
        }
    }

    // Filters the history based on criteria provided in the HistoryQuery.
    // Copy and create a new list containing only matching events.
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

    // Returns a copy of the full event history for security and encapsulation.
    public List<ActionEvent> getEvents() {
        return new ArrayList<>(this.events);
    }
}