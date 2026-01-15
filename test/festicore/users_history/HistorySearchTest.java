package festicore.users_history;

import org.junit.jupiter.api.Test;
import festicore.enums.ActionType;
import java.util.UUID;
import java.util.List;

public class HistorySearchTest {

    @Test
    public void T10_shouldFindSpecificEventByUuidAndType() throws Exception {
        // AARANGE
        User alice = new User(UUID.randomUUID(), "Alice", "a@a.com", "06", "pwd");
        ActivityHistory history = alice.getHistory();

        // create several event for Alice historic
        history.record(new ActionEvent(ActionType.LOGIN, "Alice logged in"));

        // we want to find this specific event
        ActionEvent targetEvent = new ActionEvent(ActionType.PURCHASE, "Alice bought a Rock Pass");
        UUID targetId = targetEvent.getId();
        history.record(targetEvent);

        history.record(new ActionEvent(ActionType.SEARCH, "Alice searched for 'Techno'"));

        //ACT
        // get every event
        List<ActionEvent> allEvents = history.getEvents();

        // look for the specific event
        ActionEvent foundEvent = allEvents.stream()
                .filter(e -> e.getId().equals(targetId))
                .findFirst()
                .orElse(null);

        // ASSERt
        // did we found the correct id ?
        if (foundEvent == null) {
            throw new Exception("T10 FAILED: Event with ID " + targetId + " not found!");
        }

        // look for the TYPE
        if (foundEvent.getType() != ActionType.PURCHASE) {
            throw new Exception("T10 FAILED: Wrong type! Expected PURCHASE but got " + foundEvent.getType());
        }

        //is it the same message ?
        if (!foundEvent.getSummary().equals("Alice bought a Rock Pass")) {
            throw new Exception("T10 FAILED: Summary mismatch!");
        }

        System.out.println("T10 SUCCESS | Found Event: [" + foundEvent.getType() + "] " + foundEvent.getSummary());
        System.out.println("   ID verified: " + foundEvent.getId());
    }
}