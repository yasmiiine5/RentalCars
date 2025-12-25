package com.testproject.analyticsservice.Controller;

import com.testproject.analyticsservice.model.ReservationAnalytics;
import com.testproject.analyticsservice.repository.ReservationAnalyticsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final ReservationAnalyticsRepository analyticsRepository;

    public AnalyticsController(ReservationAnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
    }

    @GetMapping("/all")
    public List<ReservationAnalytics> getAllAnalytics() {
        return analyticsRepository.findAll();
    }

    @PostMapping("/add")
    public ReservationAnalytics addAnalytics(@RequestBody ReservationAnalytics analytics) {
        return analyticsRepository.save(analytics);
    }
}
