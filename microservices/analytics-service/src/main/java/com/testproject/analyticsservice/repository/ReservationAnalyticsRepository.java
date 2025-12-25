package com.testproject.analyticsservice.repository;

import com.testproject.analyticsservice.model.ReservationAnalytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationAnalyticsRepository extends JpaRepository<ReservationAnalytics, Long> {
}
