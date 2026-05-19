package mk.finki.ukim.emt.lab1.listener;

import mk.finki.ukim.emt.lab1.event.AccommodationRentedEvent;
import mk.finki.ukim.emt.lab1.model.ActivityLog;
import mk.finki.ukim.emt.lab1.repository.ActivityLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AccommodationEventListener {

    private static final Logger log = LoggerFactory.getLogger(AccommodationEventListener.class);

    private final ActivityLogRepository activityLogRepository;

    public AccommodationEventListener(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @EventListener
    public void handleAccommodationRented(AccommodationRentedEvent event) {
        log.info("Accommodation rented: {}", event.getAccommodationName());

        ActivityLog logEntity = new ActivityLog();
        logEntity.setAccommodationName(event.getAccommodationName());
        logEntity.setEventTime(LocalDateTime.now());
        logEntity.setEventType("ACCOMMODATION_RENTED");

        activityLogRepository.save(logEntity);

        if (event.getRemainingRooms() == 0) {
            ActivityLog fullBookedLog = new ActivityLog();
            fullBookedLog.setAccommodationName(event.getAccommodationName());
            fullBookedLog.setEventTime(LocalDateTime.now());
            fullBookedLog.setEventType("FULLY_BOOKED");

            activityLogRepository.save(fullBookedLog);

            log.info("Accommodation is fully booked: {}", event.getAccommodationName());
        }
    }
}