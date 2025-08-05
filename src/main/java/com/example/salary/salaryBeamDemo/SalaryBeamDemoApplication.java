package com.example.salary.salaryBeamDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SalaryBeamDemoApplication implements CommandLineRunner {

	@Autowired
	private SalaryServiceFactory factory;

	public static void main(String[] args) {
		SpringApplication.run(SalaryBeamDemoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		double base = 10_000;

		// Define all the roles you want to process
		String[] roles = {"intern", "labor", "manager", "hr"};

		// Loop through each role, fetch its service, calculate and print
		for (String role : roles) {
			SalaryService service = factory.getServiceFor(role);git checkout -b client
git add fronted/
git commit -m "Add client project (fronted)"
git push -u origin client

			double salary = service.calculateSalary(base);
			System.out.printf("%-8s Salary: ₹%.2f%n", role.toUpperCase(), salary);
		}
	}
}
