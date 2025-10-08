package com.chekalenko.car_rent_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "capacities")
@Data
public class CapacityEntity {

    @Id
    @Column(name = "car_type", nullable = false, length = 16)
    private String carType;

    @Column(name = "capacity", nullable = false)
    private int capacity;
}
