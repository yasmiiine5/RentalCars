package com.testproject.carservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "cars")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Brand is mandatory")
    @Column(nullable = false)
    private String brand;

    @NotBlank(message = "Model is mandatory")
    @Column(nullable = false)
    private String model;

    @NotBlank(message = "License plate is mandatory")
    @Column(name = "license_plate", nullable = false, unique = true)
    private String licensePlate;

    @Column(name = "manufacturing_year")
    @Min(value = 2000, message = "Manufacturing year must be after 2000")
    @Max(value = 2024, message = "Manufacturing year cannot be in the future")
    private Integer manufacturingYear;

    @NotBlank(message = "Color is mandatory")
    private String color;

    @NotNull(message = "Daily rate is mandatory")
    @DecimalMin(value = "0.0", inclusive = false, message = "Daily rate must be greater than 0")
    @Column(name = "daily_rate", precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CarStatus status = CarStatus.AVAILABLE;

    @Enumerated(EnumType.STRING)
    @Column(name = "car_type", nullable = false)
    private CarType carType;

    @Column(name = "seating_capacity")
    @Min(value = 1, message = "Seating capacity must be at least 1")
    private Integer seatingCapacity;

    private String features;

    // Enum pour le statut de la voiture
    public enum CarStatus {
        AVAILABLE, RENTED, MAINTENANCE
    }

    // Enum pour le type de voiture
    public enum CarType {
        ECONOMY, COMPACT, INTERMEDIATE, STANDARD, FULL_SIZE, LUXURY,
        SUV, MINIVAN, CONVERTIBLE, SPORTS
    }
}