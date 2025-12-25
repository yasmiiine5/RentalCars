package com.testproject.paymentservice.dtos;


public class PaymentRequest {

    private Long customerId;
    private Long reservationId;
    private double amount;

    public PaymentRequest() {
    }

    public PaymentRequest(Long customerId, Long reservationId, double amount) {
        this.customerId = customerId;
        this.reservationId = reservationId;
        this.amount = amount;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

