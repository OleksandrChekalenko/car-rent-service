package com.chekalenko.car_rent_service.repository.jpa;

import com.chekalenko.car_rent_service.model.CapacityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CapacityJpaRepository extends JpaRepository<CapacityEntity, String> {
}


