package mk.finki.ukim.emt.lab1.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class AccommodationRentedEvent extends ApplicationEvent {

    private final Long accommodationId;
    private final String accommodationName;
    private final Integer remainingRooms;

    public AccommodationRentedEvent(Object source,
                                    Long accommodationId,
                                    String accommodationName,
                                    Integer remainingRooms) {
        super(source);
        this.accommodationId = accommodationId;
        this.accommodationName = accommodationName;
        this.remainingRooms = remainingRooms;
    }
}