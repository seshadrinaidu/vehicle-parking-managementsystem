package com.msn.vehicle_parking_panagement.service;

import com.msn.vehicle_parking_panagement.entity.VehicleEntity;

import java.util.List;

public interface VehicleService {
    VehicleEntity createSlots(VehicleEntity vehicleEntity);
    List<VehicleEntity> viewAllSlots();
    VehicleEntity viewSlotById(Long id);
    VehicleEntity updateSlotById(VehicleEntity vehicleEntity, Long id);
    void deleteSlotById(Long id);
}
