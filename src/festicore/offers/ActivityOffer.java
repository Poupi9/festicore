package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.enums.ActivityType;
import festicore.enums.OfferType;
import festicore.utility_locale.Money;
import java.time.Duration;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)

/**
 * Represents a scheduled activity offer (workshop, meet & greet, etc.).
 * 
 * Activities have a specific start time, duration, and maximum participant count.
 * The quota represents the maximum number of participants allowed.
 */
public class ActivityOffer extends Offer {
    private LocalDateTime start;
    private Duration duration;
    private ActivityType activityType;

    /**
     * Creates an activity offer with scheduling information.
     * 
     * @param title Display name of the activity
     * @param basePrice Base price before dynamic pricing
     * @param maxParticipants Maximum number of participants (quota)
     * @param activityType Type of activity (CONCERT, WORKSHOP, TALK, etc.)
     * @param start Scheduled start date/time
     * @param duration Duration of the activity
     */
    public ActivityOffer(String title, Money basePrice, int maxParticipants, ActivityType activityType, LocalDateTime start, Duration duration) {
        super(title, basePrice, maxParticipants);
        this.activityType = activityType;
        this.start = start;
        this.duration = duration;
    }

    @Override
    public OfferType getType() {
        return OfferType.ACTIVITY;
    }

    @Override
    public LocalDateTime getStartTime() {
        return start;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public Duration getDuration() {
        return duration;
    }
}
