package com.chekalenko.car_rent_service.controller;

import com.chekalenko.car_rent_service.enums.CarType;
import com.chekalenko.car_rent_service.model.request.ReservationRequest;
import com.chekalenko.car_rent_service.model.response.CarAvailabilityResponse;
import com.chekalenko.car_rent_service.model.response.ReservationResponse;
import com.chekalenko.car_rent_service.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping("/reserve")
    public ResponseEntity<ReservationResponse> createReservation(@Valid @RequestBody ReservationRequest request) {
        boolean accepted = reservationService.reserve(request);
        return ResponseEntity
                .status(accepted ? HttpStatus.CREATED : HttpStatus.CONFLICT)
                .body(new ReservationResponse(accepted));
    }

    @GetMapping("/availability")
    public ResponseEntity<CarAvailabilityResponse> getAvailability(@RequestParam CarType carType, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(new CarAvailabilityResponse(reservationService.availableOn(carType, date)));
    }
}
