package com.testproject.carservice.Repository;

import com.testproject.carservice.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RepositoryRestResource(path = "cars")
public interface CarRepository extends JpaRepository<Car, Long> {

    Optional<Car> findByLicensePlate(String licensePlate);

    List<Car> findByStatus(Car.CarStatus status);

    List<Car> findByBrandAndModel(String brand, String model);

    List<Car> findByCarType(Car.CarType carType);

    List<Car> findByDailyRateBetween(Double minRate, Double maxRate);

    boolean existsByLicensePlate(String licensePlate);
}