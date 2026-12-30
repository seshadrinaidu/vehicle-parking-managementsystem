package com.msn.vehicle_parking_panagement.controller;

import com.msn.vehicle_parking_panagement.entity.VehicleEntity;
import com.msn.vehicle_parking_panagement.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicleParkingSlots")
public class VehicleController {
    @Autowired
    VehicleService vehicleService;

    @PostMapping
    VehicleEntity createSlots(@RequestBody VehicleEntity vehicleEntity){
        return vehicleService.createSlots(vehicleEntity);
    }

    @GetMapping
    List<VehicleEntity> viewAllSlots(){
        return vehicleService.viewAllSlots();
    }


    @GetMapping("/viewSlotsById/{id}")
    VehicleEntity viewSlotsById(@PathVariable("id") Long id){
        return vehicleService.viewSlotById(id);
    }

    @PutMapping("/updatePlotsById/{id}")
    VehicleEntity updateSlotsById(@PathVariable("id") Long id, @RequestBody VehicleEntity vehicleEntity){
        return vehicleService.updateSlotById(vehicleEntity,id);
    }

    @DeleteMapping("/deleteSlotById/{id}")
    String deleteSlotById(@PathVariable("id") Long id){
        vehicleService.deleteSlotById(id);
        return "Slot with Id "+id+" deleted Successfully";
    }
}
