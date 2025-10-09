package com.chekalenko.car_rent_service.repository;

import com.chekalenko.car_rent_service.enums.CarType;
import com.chekalenko.car_rent_service.model.CapacityEntity;
import com.chekalenko.car_rent_service.model.ReservationDayEntity;
import com.chekalenko.car_rent_service.model.ReservationEntity;
import com.chekalenko.car_rent_service.model.UsageEntity;
import com.chekalenko.car_rent_service.repository.jpa.CapacityJpaRepository;
import com.chekalenko.car_rent_service.repository.jpa.ReservationDayJpaRepository;
import com.chekalenko.car_rent_service.repository.jpa.ReservationJpaRepository;
import com.chekalenko.car_rent_service.repository.jpa.UsageJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Repository
public class ReservationAvailabilityRepository implements ReservationRepository {

    private final CapacityJpaRepository capacityRepo;
    private final UsageJpaRepository usageRepo;
    private final ReservationJpaRepository reservationRepo;
    private final ReservationDayJpaRepository reservationDayRepo;

    public ReservationAvailabilityRepository(CapacityJpaRepository capacityRepo,
                                             UsageJpaRepository usageRepo,
                                             ReservationJpaRepository reservationRepo,
                                             ReservationDayJpaRepository reservationDayRepo) {
        this.capacityRepo = capacityRepo;
        this.usageRepo = usageRepo;
        this.reservationRepo = reservationRepo;
        this.reservationDayRepo = reservationDayRepo;
    }

    @Override
    @Transactional
    // better to use DTO, but steel as we have limited time we have to create a techdebt task
    public boolean tryReserve(CarType carType, LocalDate startDate, int numberOfDays) {
        CapacityEntity capacity = capacityRepo.findById(carType.name()).orElse(null);
        if (capacity == null) {
            //better to throw custom exception, but timelimit
            return false;
        }

        if (isCarAvailableDuringDays(carType, startDate, numberOfDays, capacity)) {
            return false;
        }
        //not the best decompositions, but)
        //also we have to work with dto
        ReservationEntity reservation = saveAndGetReservationEntity(carType, startDate, numberOfDays);

        return createAndSaveReservationDay(carType, startDate, numberOfDays, reservation);
    }

    private boolean isCarAvailableDuringDays(CarType carType, LocalDate startDate, int numberOfDays, CapacityEntity capacity) {
        //not the best solution, but time
        for (int i = 0; i < numberOfDays; i++) {
            LocalDate day = startDate.plusDays(i);
            UsageEntity usage = usageRepo.findForUpdate(carType.name(), day).orElse(null);
            int used = usage == null ? 0 : usage.getUsed();
            if (used >= capacity.getCapacity()) {
                return true;
            }
        }
        return false;
    }

    private ReservationEntity saveAndGetReservationEntity(CarType carType, LocalDate startDate, int numberOfDays) {
        // Create reservation identity (store start at start-of-day for now)
        ReservationEntity reservation = new ReservationEntity();
        reservation.setCarType(carType.name());
        reservation.setStartDateTime(LocalDateTime.of(startDate, java.time.LocalTime.MIDNIGHT));
        reservation.setDays(numberOfDays);
        reservation = reservationRepo.save(reservation);
        return reservation;
    }

    private boolean createAndSaveReservationDay(CarType carType, LocalDate startDate, int numberOfDays, ReservationEntity reservation) {
        // Create reservation day rows and increment counters
        for (int i = 0; i < numberOfDays; i++) {
            LocalDate day = startDate.plusDays(i);
            reservationDayRepo.save(new ReservationDayEntity(reservation, day));

            UsageEntity usage = usageRepo.findForUpdate(carType.name(), day).orElse(null);
            if (usage == null) {
                usage = new UsageEntity(carType.name(), day, 1);
            } else {
                usage.setUsed(usage.getUsed() + 1);
            }
            usageRepo.save(usage);
        }
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public int availableOn(CarType carType, LocalDate date) {
        CapacityEntity capacity = capacityRepo.findById(carType.name()).orElse(null);
        if (capacity == null) {
            return 0;
        }
        UsageEntity usage = usageRepo.findByCarTypeAndUsageDate(carType.name(), date).orElse(null);
        int used = usage == null ? 0 : usage.getUsed();
        return Math.max(capacity.getCapacity() - used, 0);
    }
}
