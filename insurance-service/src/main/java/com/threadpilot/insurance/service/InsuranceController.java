package com.threadpilot.insurance.service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/insurances")
public class InsuranceController {

    private final ServiceInsurance insuranceService;

    public InsuranceController(ServiceInsurance insuranceService) {
        this.insuranceService = insuranceService;
    }

    @GetMapping("/{personId}")
    public List<Insurance> getInsurances(@PathVariable String personId) {
        return insuranceService.getInsurances(personId);
    }
}