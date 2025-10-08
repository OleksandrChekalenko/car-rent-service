package com.chekalenko.car_rent_service.model.request;

import com.chekalenko.car_rent_service.enums.CarType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public record ReservationRequest(
        @NotNull CarType carType,
        @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDateTime,
        //have to use values from the config
        @Min(1) int days
) {
}