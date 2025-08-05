package com.example.salary.salaryBeamDemo;

import org.springframework.stereotype.Component;

@Component("laborSalaryService")
public class LaborSalaryService implements SalaryService {
    @Override
    public double calculateSalary(double basePay) {
        return basePay * 1.10; // 10% bonus
    }
}
