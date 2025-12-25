package com.testproject.rentalservice.FeignClient;

import com.testproject.rentalservice.dtos.CarDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "car-service")
public interface CarClient {

    @GetMapping("/api/cars/{id}")
    CarDto getCarById(@PathVariable("id") Long id);

    @GetMapping("/api/cars/available")
    List<CarDto> getAvailableCars(@RequestParam("startDate") String start, @RequestParam("endDate") String end);
}
