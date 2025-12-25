package com.testproject.rentalservice.mappers;



import com.testproject.rentalservice.model.Reservation;
import com.testproject.rentalservice.dtos.ReservationDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    ReservationMapper INSTANCE = Mappers.getMapper(ReservationMapper.class);

    ReservationDto toDto(Reservation reservation);
    Reservation toEntity(ReservationDto reservationDto);
}

