package com.chekalenko.car_rent_service.repository.jpa;

import com.chekalenko.car_rent_service.model.ReservationDayEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReservationDayJpaRepository extends JpaRepository<ReservationDayEntity, UUID> {
}


