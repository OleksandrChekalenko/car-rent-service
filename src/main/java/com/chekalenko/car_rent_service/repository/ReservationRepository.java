package com.chekalenko.car_rent_service.repository;

import com.chekalenko.car_rent_service.enums.CarType;

import java.time.LocalDate;

public interface ReservationRepository {
    boolean tryReserve(CarType carType, LocalDate startDate, int numberOfDays);

    int availableOn(CarType carType, LocalDate date);
}
