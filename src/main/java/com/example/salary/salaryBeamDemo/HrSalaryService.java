package com.example.salary.salaryBeamDemo;

import org.springframework.stereotype.Component;

@Component("hrSalaryService")
public class HrSalaryService implements SalaryService {
    @Override
    public double calculateSalary(double basePay) {
        return basePay * 1.20; // 20% bonus
    }
}
