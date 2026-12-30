package EmployeeData.demo;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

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
			Scanner scanner = new Scanner(System.in);
			try {
				while (true) {
					System.out.println();
					System.out.println("=== Employee Management ===");
					System.out.println("1. Create employee");
					System.out.println("2. List all employees");
					System.out.println("3. Update employee");
					System.out.println("4. Delete employee");
					System.out.println("5. Exit");
					String choice = prompt(scanner, "Enter your choice (1-5): ");

					try {
						switch (choice) {
						case "1" -> create(scanner, service);
						case "2" -> list(service);
						case "3" -> update(scanner, service);
						case "4" -> delete(scanner, service);
						case "5" -> {
							System.out.println("Exiting.");
							return;
						}
						default -> System.out.println("Invalid choice. Please enter a number from 1 to 5.");
						}
					} catch (IllegalArgumentException | org.springframework.dao.DataAccessException ex) {
						System.out.println("Operation failed: " + ex.getMessage());
					}
				}
			} catch (NoSuchElementException ex) {
				System.out.println("Input closed. Exiting.");
			}
		};
	}

	private static void create(Scanner scanner, EmployeeService service) {
		System.out.println("=== CREATE ===");
		Employee employee = readEmployee(scanner);
		System.out.println("Inserted: " + service.createEmployee(employee));
	}

	private static void list(EmployeeService service) {
		System.out.println("=== READ ALL ===");
		List<Employee> employees = service.getAllEmployees();
		if (employees.isEmpty()) {
			System.out.println("No employees found.");
		} else {
			employees.forEach(System.out::println);
		}
	}

	private static void update(Scanner scanner, EmployeeService service) {
		System.out.println("=== UPDATE ===");
		Long id = readLong(scanner, "Enter employee id to update: ");
		Employee changes = readEmployee(scanner);
		System.out.println("Updated: " + service.updateEmployee(id, changes));
	}

	private static void delete(Scanner scanner, EmployeeService service) {
		System.out.println("=== DELETE ===");
		Long id = readLong(scanner, "Enter employee id to delete: ");
		service.deleteEmployee(id);
		System.out.println("Deleted employee with id " + id);
	}

	private static Employee readEmployee(Scanner scanner) {
		String name = readRequired(scanner, "Enter name: ");
		String email = readRequired(scanner, "Enter email: ");
		String department = prompt(scanner, "Enter department: ");
		double salary = readDouble(scanner, "Enter salary: ");
		return new Employee(name, email, department, salary);
	}

	private static String prompt(Scanner scanner, String message) {
		System.out.print(message);
		System.out.flush();
		return scanner.nextLine().trim();
	}

	private static String readRequired(Scanner scanner, String message) {
		while (true) {
			String value = prompt(scanner, message);
			if (!value.isEmpty()) {
				return value;
			}
			System.out.println("This field is required.");
		}
	}

	private static Long readLong(Scanner scanner, String message) {
		while (true) {
			try {
				return Long.valueOf(prompt(scanner, message));
			} catch (NumberFormatException ex) {
				System.out.println("Please enter a valid whole number.");
			}
		}
	}

	private static double readDouble(Scanner scanner, String message) {
		while (true) {
			try {
				double value = Double.parseDouble(prompt(scanner, message));
				if (value >= 0) {
					return value;
				}
				System.out.println("Salary cannot be negative.");
			} catch (NumberFormatException ex) {
				System.out.println("Please enter a valid number.");
			}
		}
	}

}
