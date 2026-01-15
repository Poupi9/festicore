package festicore.core_create;
import java.util.ArrayList;
import java.util.List;

import festicore.offers.Offer;

/**
 * Container for all festival offers (tickets, passes, activities).
 * 
 * Maintains a list of available offers that can be browsed and purchased.
 */
public class Catalog {
    private List<Offer> offers;

    public Catalog() {
        this.offers = new ArrayList<>();
    }

    /**
     * Adds an offer to the catalog.
     * 
     * @param offer The offer to add
     */
    public void add(Offer offer) {
        this.offers.add(offer);
    }

    public List<Offer> getOffers() {
        return offers; }
}
