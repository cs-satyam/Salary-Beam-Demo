package com.example.salary.salaryBeamDemo;

import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class SalaryServiceFactory {

    private final Map<String, SalaryService> services;

    // Spring will auto-inject all SalaryService beans into this map,
    // keyed by their bean names (e.g. "internSalaryService")
    public SalaryServiceFactory(Map<String, SalaryService> services) {
        this.services = services;
    }

    public SalaryService getServiceFor(String role) {
        // Build the bean name and look it up in the map
        return services.get(role + "SalaryService");
    }
}
