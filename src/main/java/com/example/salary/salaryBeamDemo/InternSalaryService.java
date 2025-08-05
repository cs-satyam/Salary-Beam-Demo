package com.example.salary.salaryBeamDemo;

import org.springframework.stereotype.Component;

@Component("internSalaryService")
public class InternSalaryService  implements SalaryService{
    @Override
    public double calculateSalary(double basePay) {
        return basePay*0.05;
    }
}
