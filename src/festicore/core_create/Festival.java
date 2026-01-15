package festicore.core_create;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.time.*;

import festicore.business_logic.CapacityManager;

/**
 * Represents a festival with calendar, stages, catalog, and capacity management.
 */
public class Festival {
    private String name;
    private Locale locale;
    private ZoneId zoneId;

    private FestivalCalendar calendar;
    private List<Stage> stages;

    private Catalog catalog;
    private CapacityManager capacityManager;

    /**
     * Creates a new festival with date range and locale settings.
     * 
     * Initializes calendar, empty stage list, catalog, and capacity manager.
     * 
     * @param name Festival name
     * @param startDate First day of the festival
     * @param endDate Last day of the festival
     * @param locale Locale for currency and date formatting
     * @param zoneId Time zone for schedule management
     */
    public Festival(String name, LocalDate startDate, LocalDate endDate, Locale locale, ZoneId zoneId) {
        this.name = name;
        this.locale = locale;
        this.zoneId = zoneId;

        this.calendar = new FestivalCalendar(startDate, endDate);
        this.stages = new ArrayList<>();

        this.catalog = new Catalog();
        this.capacityManager = new CapacityManager();
    }

    /**
     * Adds a stage to the festival.
     * 
     * @param stage The stage to add
     */
    public void addStage(Stage stage) {
        this.stages.add(stage);
    }

    /**
     * Schedules a concert in the festival calendar.
     * 
     * @param concert The concert to schedule
     * @throws IllegalArgumentException if concert date is outside festival date range
     */
    public void scheduleConcert(Concert concert) {
        this.calendar.addConcert(concert);
    }

    /**
     * Searches for concerts on a specific date and stage.
     * 
     * @param date Date to search
     * @param stageName Stage name (case-insensitive)
     * @return List of matching concerts, empty if none found
     */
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