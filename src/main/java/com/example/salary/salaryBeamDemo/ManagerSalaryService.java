package com.example.salary.salaryBeamDemo;

import org.springframework.stereotype.Component;

@Component("managerSalaryService")
public class ManagerSalaryService implements SalaryService {
    @Override
    public double calculateSalary(double basePay) {
        return basePay * 1.30; // 30% bonus
    }
}
