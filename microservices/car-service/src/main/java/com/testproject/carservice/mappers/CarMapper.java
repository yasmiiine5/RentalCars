package com.testproject.carservice.mappers;


import com.testproject.carservice.model.Car;
import com.testproject.carservice.dtos.CarDto;

public class CarMapper {

    public static CarDto toDTO(Car car) {
        if (car == null) return null;
        return new CarDto(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getLicensePlate(),
                car.getManufacturingYear(),
                car.getColor(),
                car.getDailyRate(),
                car.getStatus(),
                car.getCarType(),
                car.getSeatingCapacity(),
                car.getFeatures()
        );
    }

    public static Car toEntity(CarDto carDTO) {
        if (carDTO == null) return null;
        Car car = new Car();
        car.setId(carDTO.getId());
        car.setBrand(carDTO.getBrand());
        car.setModel(carDTO.getModel());
        car.setLicensePlate(carDTO.getLicensePlate());
        car.setManufacturingYear(carDTO.getManufacturingYear());
        car.setColor(carDTO.getColor());
        car.setDailyRate(carDTO.getDailyRate());
        car.setStatus(carDTO.getStatus());
        car.setCarType(carDTO.getCarType());
        car.setSeatingCapacity(carDTO.getSeatingCapacity());
        car.setFeatures(carDTO.getFeatures());
        return car;
    }
}
