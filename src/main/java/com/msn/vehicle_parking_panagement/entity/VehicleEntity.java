package com.msn.vehicle_parking_panagement.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="vehicles")
@Setter
@Getter
public class VehicleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String vehicleNumber;
    private String ownerName;
    private String parkingSlot;
    private LocalDate entryTime;
    private LocalDate exitTime;
    private String parkingStatus;

}
