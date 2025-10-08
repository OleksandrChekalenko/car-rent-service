package com.chekalenko.car_rent_service.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservations_usage")
@Data
@NoArgsConstructor
public class UsageEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "car_type", nullable = false, length = 16)
    private String carType;

    @Column(name = "usage_date", nullable = false)
    private LocalDate usageDate;

    @Column(name = "used", nullable = false)
    private int used;

    public UsageEntity(String carType, LocalDate date, int used) {
        this.id = UUID.randomUUID();
        this.carType = carType;
        this.usageDate = date;
        this.used = used;
    }

    @PrePersist
    void prePersist() {
        if (id == null) id = UUID.randomUUID();
    }
}
