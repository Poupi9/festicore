package festicore.offers;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import festicore.enums.ActivityType;
import festicore.enums.OfferType;
import festicore.utility_locale.Money;
import java.time.Duration;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)

public class ActivityOffer extends Offer {
    private LocalDateTime start;
    private Duration duration;
    private ActivityType activityType;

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
