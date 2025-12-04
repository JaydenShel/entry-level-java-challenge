package com.challenge.api.service;
import com.challenge.api.model.CreateEmployee;
import com.challenge.api.model.Employee;
import com.challenge.api.model.MockEmployee;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    /**
     * Mock persistence layer. Store and construct mock employee data to be fetched
     */
    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        MockEmployee john = new MockEmployee();
        john.setUuid(UUID.randomUUID());
        john.setFirstName("John");
        john.setLastName("Doe");
        john.setFullName("John Doe");
        john.setAge(28);
        john.setSalary(100000);
        john.setJobTitle("Software Engineer");
        john.setEmail("john@example.com");
        john.setContractHireDate(Instant.now());

        MockEmployee Richard = new MockEmployee();
        Richard.setUuid(UUID.randomUUID());
        Richard.setFirstName("Richard");
        Richard.setLastName("Brown");
        Richard.setFullName("Richard Brown");
        Richard.setAge(23);
        Richard.setSalary(80000);
        Richard.setJobTitle("DevOps Engineer");
        Richard.setEmail("Richard@example.com");
        Richard.setContractHireDate(Instant.now());

        employees.add(john);
        employees.add(Richard);
    }

    /**
     * Return all Employees.
     */
    public List<Employee> getEmployees() {
        return employees;
    }

    /**
     * Return a single employee by their UUID.
     */
    public Employee getEmployee(UUID uuid) {
        for (Employee employee : employees) {
            if (employee.getUuid().equals(uuid)) {
                return employee;
            }
        }
        return null;
    }

    /**
     * Create a new employee using createEmployee class and request body.
     */
    public Employee createEmployee(CreateEmployee createEmployee) {
        Employee newEmployee = new MockEmployee();
        newEmployee.setFirstName(createEmployee.getFirstName());
        newEmployee.setLastName(createEmployee.getLastName());
        newEmployee.setAge(createEmployee.getAge());
        newEmployee.setSalary(createEmployee.getSalary());
        newEmployee.setJobTitle(createEmployee.getJobTitle());
        newEmployee.setEmail(createEmployee.getEmail());
        newEmployee.setContractHireDate(Instant.now());
        newEmployee.setUuid(UUID.randomUUID());
        employees.add(newEmployee);
        return newEmployee;
    }
}
