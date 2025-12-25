package com.testproject.carservice.Service;

import com.testproject.carservice.model.Car;
import com.testproject.carservice.Repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }

    public Optional<Car> getCarByLicensePlate(String licensePlate) {
        return carRepository.findByLicensePlate(licensePlate);
    }

    public List<Car> getAvailableCars() {
        return carRepository.findByStatus(Car.CarStatus.AVAILABLE);
    }

    public List<Car> getCarsByType(Car.CarType carType) {
        return carRepository.findByCarType(carType);
    }

    public Car createCar(Car car) {
        if (carRepository.existsByLicensePlate(car.getLicensePlate())) {
            throw new RuntimeException("Car with license plate " + car.getLicensePlate() + " already exists");
        }
        return carRepository.save(car);
    }

    public Car updateCar(Long id, Car carDetails) {
        return carRepository.findById(id)
                .map(car -> {
                    car.setBrand(carDetails.getBrand());
                    car.setModel(carDetails.getModel());
                    car.setColor(carDetails.getColor());
                    car.setManufacturingYear(carDetails.getManufacturingYear());
                    car.setDailyRate(carDetails.getDailyRate());
                    car.setStatus(carDetails.getStatus());
                    car.setCarType(carDetails.getCarType());
                    car.setSeatingCapacity(carDetails.getSeatingCapacity());
                    car.setFeatures(carDetails.getFeatures());
                    return carRepository.save(car);
                })
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    }

    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }

    public Car updateCarStatus(Long id, Car.CarStatus status) {
        return carRepository.findById(id)
                .map(car -> {
                    car.setStatus(status);
                    return carRepository.save(car);
                })
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    }
}