package com.testproject.carservice.Controller;

import com.testproject.carservice.dtos.CarDto;
import com.testproject.carservice.mappers.CarMapper;
import com.testproject.carservice.Service.CarService;
import com.testproject.carservice.model.Car;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    // Tous les cars
    @GetMapping
    public ResponseEntity<List<CarDto>> getAllCars() {
        List<CarDto> carsDto = carService.getAllCars().stream()
                .map(CarMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(carsDto);
    }
    @GetMapping("/")
    public String home() {
        return "Car service is running!";
    }
    // Cars disponibles
    @GetMapping("/available")
    public ResponseEntity<List<CarDto>> getAvailableCars() {
        List<CarDto> carsDto = carService.getAvailableCars().stream()
                .map(CarMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(carsDto);
    }

    // Car par ID
    @GetMapping("/{id}")
    public ResponseEntity<CarDto> getCarById(@PathVariable Long id) {
        return carService.getCarById(id)
                .map(CarMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Car par immatriculation
    @GetMapping("/license/{licensePlate}")
    public ResponseEntity<CarDto> getCarByLicensePlate(@PathVariable String licensePlate) {
        return carService.getCarByLicensePlate(licensePlate)
                .map(CarMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Cars par type
    @GetMapping("/type/{carType}")
    public ResponseEntity<List<CarDto>> getCarsByType(@PathVariable Car.CarType carType) {
        List<CarDto> carsDto = carService.getCarsByType(carType).stream()
                .map(CarMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(carsDto);
    }

    // Création d'une voiture
    @PostMapping
    public ResponseEntity<CarDto> createCar(@Valid @RequestBody Car car) {
        Car created = carService.createCar(car);
        return ResponseEntity.ok(CarMapper.toDTO(created));
    }

    // Mise à jour d'une voiture
    @PutMapping("/{id}")
    public ResponseEntity<CarDto> updateCar(@PathVariable Long id, @Valid @RequestBody Car carDetails) {
        Car updated = carService.updateCar(id, carDetails);
        return ResponseEntity.ok(CarMapper.toDTO(updated));
    }

    // Mise à jour du statut
    @PatchMapping("/{id}/status")
    public ResponseEntity<CarDto> updateCarStatus(@PathVariable Long id, @RequestParam Car.CarStatus status) {
        Car updated = carService.updateCarStatus(id, status);
        return ResponseEntity.ok(CarMapper.toDTO(updated));
    }

    // Suppression
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }
}
