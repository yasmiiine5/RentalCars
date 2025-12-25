package com.testproject.carservice.dtos;

import com.testproject.carservice.model.Car;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarDto {
    private Long id;
    private String brand;
    private String model;
    private String licensePlate;
    private Integer manufacturingYear;
    private String color;
    private BigDecimal dailyRate;
    private Car.CarStatus status;
    private Car.CarType carType;
    private Integer seatingCapacity;
    private String features;

    public Double getPricePerDay() {
        return dailyRate != null ? dailyRate.doubleValue() : 0.0;
    }
}
