package EmployeeData.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import EmployeeData.demo.entity.Employee;
import EmployeeData.demo.service.EmployeeService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner run(EmployeeService service) {
		return args -> {
			System.out.println("=== CREATE ===");
			Employee e1 = service.createEmployee(new Employee("Asha", "asha@example.com", "IT", 50000));
			Employee e2 = service.createEmployee(new Employee("Ravi", "ravi@example.com", "HR", 45000));
			System.out.println("Inserted: " + e1);
			System.out.println("Inserted: " + e2);

			System.out.println("=== READ ALL ===");
			service.getAllEmployees().forEach(System.out::println);

			System.out.println("=== UPDATE ===");
			Employee changes = new Employee("Asha K", "asha@example.com", "Finance", 60000);
			System.out.println("Updated: " + service.updateEmployee(e1.getId(), changes));

			System.out.println("=== DELETE ===");
			service.deleteEmployee(e2.getId());
			System.out.println("Deleted employee with id " + e2.getId());

			System.out.println("=== READ ALL (after update and delete) ===");
			service.getAllEmployees().forEach(System.out::println);
		};
	}

}
