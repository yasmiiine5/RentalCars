package com.testproject.rentalservice.Service;


import com.testproject.rentalservice.model.Reservation;
import com.testproject.rentalservice.Repository.ReservationRepository;
import com.testproject.rentalservice.FeignClient.CarClient;
//import com.testproject.carservice.dtos.CarDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final CarClient carClient;

    public Reservation createReservation(Reservation reservation) {
        // Vérifier la disponibilité de la voiture via le FeignClient
        List<Reservation> existingReservations = reservationRepository
                .findByCarIdAndEndDateAfterAndStartDateBefore(
                        reservation.getCarId(),
                        reservation.getStartDate(),
                        reservation.getEndDate()
                );

        if (!existingReservations.isEmpty()) {
            throw new RuntimeException("Car is already reserved during this period");
        }

        // Récupérer le prix de la voiture depuis car-service
//        CarDto car = carClient.getCarById(reservation.getCarId());
//        long days = reservation.getEndDate().toEpochDay() - reservation.getStartDate().toEpochDay();
//        reservation.setTotalPrice(car.getPricePerDay() * days);

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
