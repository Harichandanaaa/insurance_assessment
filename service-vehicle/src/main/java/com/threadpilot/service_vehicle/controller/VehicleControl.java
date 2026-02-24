package com.threadpilot.service_vehicle.controller;

import com.threadpilot.service_vehicle.Vehicle;
import com.threadpilot.service_vehicle.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/vehicles")
public class VehicleControl {

    private final VehicleService vehicleService;

    public VehicleControl(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/{regNumber}")
    public Vehicle getVehicle(@PathVariable String regNumber) {
        return vehicleService.getVehicleByRegNumber(regNumber);
    }

    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    @GetMapping
    public Map<String, Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @DeleteMapping("/{regNumber}")
    public void deleteVehicle(@PathVariable String regNumber) {
        vehicleService.deleteVehicle(regNumber);
    }

    @PutMapping("/{regNumber}")
    public Vehicle updateVehicle(@PathVariable String regNumber,
                                 @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(regNumber, vehicle);
    }

    @PutMapping("/{regNumber}")
    public Map<String, Vehicle> updateVehicle11(@PathVariable String regNumber,
                                                @RequestBody Vehicle vehicle) {
        vehicleService.updateVehicle(regNumber, vehicle);
        return vehicleService.getAllVehicles();
    }

    /*public Map<String, Vehicle> updateVehicle(...) {
        Vehicle oldVehicle = vehicleService.getVehicle(regNumber);
        Vehicle updatedVehicle = vehicleService.updateVehicle(regNumber, vehicle);

        Map<String, Vehicle> response = new HashMap<>();
        response.put("old", oldVehicle);
        response.put("updated", updatedVehicle);

        return response;
    }*/
}