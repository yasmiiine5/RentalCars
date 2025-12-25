package com.testproject.analyticsservice.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ReservationAnalytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long carId;
    private int totalReservations;
    private double occupationRate;

    public ReservationAnalytics() {
    }

    public ReservationAnalytics(Long carId, int totalReservations, double occupationRate) {
        this.carId = carId;
        this.totalReservations = totalReservations;
        this.occupationRate = occupationRate;
    }

    public Long getId() {
        return id;
    }

    public Long getCarId() {
        return carId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
    }

    public int getTotalReservations() {
        return totalReservations;
    }

    public void setTotalReservations(int totalReservations) {
        this.totalReservations = totalReservations;
    }

    public double getOccupationRate() {
        return occupationRate;
    }

    public void setOccupationRate(double occupationRate) {
        this.occupationRate = occupationRate;
    }
}
