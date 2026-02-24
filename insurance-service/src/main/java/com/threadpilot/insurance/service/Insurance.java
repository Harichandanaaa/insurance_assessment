package com.threadpilot.insurance.service;

public class Insurance {

    private String type;
    private double premium;
    private Object vehicle;

    public Insurance(String type, double premium, Object vehicle) {
        this.type = type;
        this.premium = premium;
        this.vehicle = vehicle;
    }

    public String getType() {
        return type;
    }

    public double getPremium() {
        return premium;
    }

    public Object getVehicle() {
        return vehicle;
    }
}