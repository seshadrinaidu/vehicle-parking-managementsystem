package com.msn.vehicle_parking_panagement.repository;

import com.msn.vehicle_parking_panagement.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepo extends JpaRepository<VehicleEntity,Long> {
}
