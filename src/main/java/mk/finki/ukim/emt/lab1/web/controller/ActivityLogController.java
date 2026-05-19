package mk.finki.ukim.emt.lab1.web.controller;

import mk.finki.ukim.emt.lab1.model.ActivityLog;
import mk.finki.ukim.emt.lab1.repository.ActivityLogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
public class ActivityLogController {

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogController(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    @GetMapping
    public Page<ActivityLog> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return activityLogRepository.findAll(PageRequest.of(page, size));
    }
}