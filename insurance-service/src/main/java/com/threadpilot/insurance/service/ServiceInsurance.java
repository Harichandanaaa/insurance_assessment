package com.threadpilot.insurance.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ServiceInsurance {

    private final RestTemplate restTemplate;

    public ServiceInsurance(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Value("${feature.car-insurance.enabled}")
    private boolean carInsuranceEnabled;

    @Value("${feature.car-insurance.allowed-users}")
    private String allowedUsers;

    @Value("${feature.discount.enabled}")
    private boolean discountEnabled;

    @Value("${feature.discount.allowed-users}")
    private String discountAllowedUsers;

    @Value("${feature.discount.percentage}")
    private int discountPercentage;

    public List<Insurance> getInsurances(String personId) {

        List<Insurance> insurances = new ArrayList<>();

        // Core features (always stable)
        insurances.add(new Insurance("Pet Insurance", 10, null));
        insurances.add(new Insurance("Health Insurance", 20, null));

        List<String> allowedUserList = Arrays.asList(allowedUsers.split(","));

        if (carInsuranceEnabled && allowedUserList.contains(personId)) {

            Object vehicle = restTemplate.getForObject(
                    "http://localhost:8080/vehicles/KA01AB5678",
                    Object.class
            );

            double premium = 30;

            List<String> discountUsers =
                    Arrays.asList(discountAllowedUsers.split(","));

            if (discountEnabled && discountUsers.contains(personId)) {
                premium = premium - (premium * discountPercentage / 100.0);
            }

            insurances.add(new Insurance("Car Insurance", premium, vehicle));
        }

        return insurances;
    }
}