package com.msn.vehicle_parking_panagement.service;

import com.msn.vehicle_parking_panagement.entity.VehicleEntity;
import com.msn.vehicle_parking_panagement.repository.VehicleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleImpl implements VehicleService{
    @Autowired
    VehicleRepo vehicleRepo;

    @Override
    public VehicleEntity createSlots(VehicleEntity vehicleEntity) {
        return vehicleRepo.save(vehicleEntity);
    }

    @Override
    public List<VehicleEntity> viewAllSlots() {
        return vehicleRepo.findAll();
    }

    @Override
    public VehicleEntity viewSlotById(Long id) {
        return vehicleRepo.findById(id).get();
    }

    @Override
    public VehicleEntity updateSlotById(VehicleEntity vehicleEntity, Long id) {
        VehicleEntity vehicleEntity1=viewSlotById(id);
        vehicleEntity1.setOwnerName(vehicleEntity.getOwnerName());
        vehicleEntity1.setParkingSlot(vehicleEntity.getParkingSlot());
        vehicleEntity1.setEntryTime(vehicleEntity.getEntryTime());
        vehicleEntity1.setExitTime(vehicleEntity.getExitTime());
        vehicleEntity1.setParkingStatus(vehicleEntity.getParkingStatus());
        return vehicleRepo.save(vehicleEntity1);
    }

    @Override
    public void deleteSlotById(Long id) {
        VehicleEntity existingSlot = viewSlotById(id);
        vehicleRepo.deleteById(existingSlot.getId());
    }
}
