package com.threadpilot.service_vehicle;

public class Vehicle {

    private String regNumber;
    private String ownerName;
    private String model;

    public Vehicle(String regNumber, String ownerName, String model) {
        this.regNumber = regNumber;
        this.ownerName = ownerName;
        this.model = model;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getModel() {
        return model;
    }
}