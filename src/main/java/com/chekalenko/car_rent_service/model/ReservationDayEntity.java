package com.chekalenko.car_rent_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservation_days")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDayEntity {

    @Id
    @Column(name = "id")
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "reservation_id", nullable = false)
    private ReservationEntity reservation;

    @Column(name = "usage_date", nullable = false)
    private LocalDate usageDate;

    public ReservationDayEntity(ReservationEntity reservation, LocalDate usageDate) {
        this.reservation = reservation;
        this.usageDate = usageDate;
    }

    @PrePersist
    void prePersist() {
        if (id == null) id = UUID.randomUUID();
    }
}
