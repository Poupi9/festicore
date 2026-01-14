package festicore.users_history;

import java.time.LocalDateTime;
import festicore.enums.ActionType;

//Set up a search criteria object used to filter the user's activity history.

public class HistoryQuery {
    private ActionType typeFilter;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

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