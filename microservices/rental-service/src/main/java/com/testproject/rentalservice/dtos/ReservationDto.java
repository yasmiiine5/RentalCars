package com.testproject.rentalservice.dtos;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDto {
    private Long id;
    private Long carId;
    private Long clientId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double totalPrice;
}

