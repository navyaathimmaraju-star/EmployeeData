package EmployeeData.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import EmployeeData.demo.entity.Employee;
import EmployeeData.demo.repository.EmployeeRepository;
import EmployeeData.demo.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existing = employeeRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Employee not found with id " + id));
		existing.setName(employee.getName());
		existing.setEmail(employee.getEmail());
		existing.setDepartment(employee.getDepartment());
		existing.setSalary(employee.getSalary());
		return employeeRepository.save(existing);
	}

	@Override
	public void deleteEmployee(Long id) {
		if (!employeeRepository.existsById(id)) {
			throw new IllegalArgumentException("Employee not found with id " + id);
		}
		employeeRepository.deleteById(id);
	}
}
