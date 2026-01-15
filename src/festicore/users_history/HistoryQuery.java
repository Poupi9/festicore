package festicore.users_history;

import java.time.LocalDateTime;
import festicore.enums.ActionType;

/**
 * Search criteria object for filtering user activity history.
 * 
 * Encapsulates filter parameters (action type, date range) used by ActivityHistory
 * to query and retrieve matching events. Null values act as wildcards.
 */
public class HistoryQuery {
    private ActionType typeFilter;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    /**
     * Creates a query with action type filter.
     * 
     * Date range filters (startDate, endDate) remain null and act as wildcards.
     * Use setters to add date range constraints if needed.
     * 
     * @param typeFilter Action type to filter by, null to match all types
     */
    public HistoryQuery(ActionType typeFilter) {
        this.typeFilter = typeFilter;
    }

    public ActionType getTypeFilter() {
        return typeFilter;
    }
    public LocalDateTime getStartDate(){
        return startDate;
    }

    public LocalDateTime getEndDate(){
        return endDate;
    }
}