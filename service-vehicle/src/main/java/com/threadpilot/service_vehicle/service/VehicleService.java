package com.threadpilot.service_vehicle.service;

import com.threadpilot.service_vehicle.Vehicle;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class VehicleService {

    private Map<String, Vehicle> vehicleMap = new HashMap<>();

    public VehicleService() {
        vehicleMap.put("TG01AB5678",
                new Vehicle("TG01AB5678", "Hari", "Kia Seltos"));
    }

    public Vehicle getVehicleByRegNumber(String regNumber) {
        return vehicleMap.get(regNumber);
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        vehicleMap.put(vehicle.getRegNumber(), vehicle);
        return vehicle;
    }

    public Map<String, Vehicle> getAllVehicles() {
        return vehicleMap;
    }

    public void deleteVehicle(String regNumber) {
        vehicleMap.remove(regNumber);
    }

    public Vehicle updateVehicle(String regNumber, Vehicle vehicle) {
        vehicleMap.put(regNumber, vehicle);
        return vehicle;
    }

}