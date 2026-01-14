package festicore.business_logic;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class CapacityManager {
    // Attributs visibles sur l'UML
    private int maxVisitorsPerDay;
    private Map<LocalDate, Integer> visitorsBookedPerDay;

    public CapacityManager() {
        this.visitorsBookedPerDay = new HashMap<>();
        this.maxVisitorsPerDay = 5000; // Valeur par défaut exemple
    }
}
