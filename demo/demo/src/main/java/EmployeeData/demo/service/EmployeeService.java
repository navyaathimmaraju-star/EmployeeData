package EmployeeData.demo.service;

import java.util.List;

import EmployeeData.demo.entity.Employee;

public interface EmployeeService {

	Employee createEmployee(Employee employee);

	List<Employee> getAllEmployees();

	Employee updateEmployee(Long id, Employee employee);

	void deleteEmployee(Long id);
}
