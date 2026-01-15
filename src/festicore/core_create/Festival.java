package festicore.core_create;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.time.*;

import festicore.business_logic.CapacityManager;

public class Festival {
    private String name;
    private Locale locale; // Ex: Locale.FRANCE for display in €
    private ZoneId zoneId; // Ex: ZoneId.of("Europe/Paris") pour gérer les horaires

    private FestivalCalendar calendar;
    private List<Stage> stages;

    private Catalog catalog;            // Core (local)
    private CapacityManager capacityManager;

    public Festival(String name, LocalDate startDate, LocalDate endDate, Locale locale, ZoneId zoneId) {
        this.name = name;
        this.locale = locale;
        this.zoneId = zoneId;

        this.calendar = new FestivalCalendar(startDate, endDate);
        this.stages = new ArrayList<>();

        this.catalog = new Catalog();
        this.capacityManager = new CapacityManager();
    }

    public void addStage(Stage stage) {
        this.stages.add(stage);
    }

    public void scheduleConcert(Concert concert) {
        this.calendar.addConcert(concert);
    }

    public List<Concert> searchProgram(LocalDate date, String stageName) {
        return this.calendar.findConcerts(date, stageName);
    }

    public String getName() {
        return name;
    }
    public Locale getLocale() {
        return locale;
    }
    public ZoneId getZoneId() {
        return zoneId;
    }
    public List<Concert> getProgram() {
        return calendar.getConcerts();
    }
    public List<Stage> getStages() {
        return stages;
    }
}