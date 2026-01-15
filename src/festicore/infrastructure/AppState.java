package festicore.infrastructure;

import java.util.ArrayList;
import java.util.List;

import festicore.users_history.User;
import festicore.offers.Offer;
import festicore.sales.Reservation;
import festicore.core_create.Concert;

/**
 * Global container for all application data.
 * 
 * Maintains all domain entities (users, offers, reservations, concerts) in memory.
 * Lists are initialized to empty to prevent NullPointerExceptions. Used as the
 * root object for JSON serialization/deserialization.
 */
public class AppState {

    // We initialize the lists to avoid NullPointerExceptions
    public List<User> users = new ArrayList<>();
    public List<Offer> offers = new ArrayList<>();
    public List<Reservation> reservations = new ArrayList<>();
    public List<Concert> concerts = new ArrayList<>();

    public AppState() {}

    /**
     * Clears all data from the application state.
     * 
     * Removes all users, offers, reservations, and concerts. Useful for testing
     * or resetting the application to an empty state.
     */
    public void clearAll() {
        users.clear();
        offers.clear();
        reservations.clear();
        concerts.clear();
    }
}