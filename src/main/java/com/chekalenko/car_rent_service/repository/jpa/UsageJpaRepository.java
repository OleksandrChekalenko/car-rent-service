package com.chekalenko.car_rent_service.repository.jpa;

import com.chekalenko.car_rent_service.model.UsageEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface UsageJpaRepository extends JpaRepository<UsageEntity, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select u from UsageEntity u where u.carType = :carType and u.usageDate = :usageDate")
    Optional<UsageEntity> findForUpdate(@Param("carType") String carType, @Param("usageDate") LocalDate usageDate);

    Optional<UsageEntity> findByCarTypeAndUsageDate(String carType, LocalDate usageDate);
}
