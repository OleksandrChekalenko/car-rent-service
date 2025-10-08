package com.chekalenko.car_rent_service.service;

import com.chekalenko.car_rent_service.enums.CarType;
import com.chekalenko.car_rent_service.model.request.ReservationRequest;
import com.chekalenko.car_rent_service.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository repository;

    public boolean reserve(ReservationRequest request) {
        return reserveAt(request.carType(), request.startDateTime(), request.days());
    }

    public boolean reserveAt(CarType carType, LocalDateTime startDateTime, int numberOfDays) {
        return repository.tryReserve(carType, startDateTime.toLocalDate(), numberOfDays);
    }

    public boolean reserve(CarType carType, LocalDate startDate, int numberOfDays) {
        return repository.tryReserve(carType, startDate, numberOfDays);
    }

    public int availableOn(CarType carType, LocalDate date) {
        return repository.availableOn(carType, date);
    }
}
