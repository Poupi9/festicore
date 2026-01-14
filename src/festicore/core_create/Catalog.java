package festicore.core_create;
import java.util.ArrayList;
import java.util.List;

import festicore.offers.Offer;

public class Catalog {
    private List<Offer> offers;

    public Catalog() {
        this.offers = new ArrayList<>();
    }
    public void add(Offer offer) {
        this.offers.add(offer);
    }

    public List<Offer> getOffers() {
        return offers; }
}
