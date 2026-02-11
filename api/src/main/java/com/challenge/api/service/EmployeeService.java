package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.model.EmployeeRequest;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class EmployeeService {

    public List<Employee> getAllEmployees() {
        List<Employee> employees = List.of(
            createEmployee(createEmployeeRequestBody(UUID.randomUUID(), "Trevor", "Gross", "Trevor Gross", 100000, 21, "Software Engineer", "grosstrevor000@gmail.com", Instant.now(), null)),
            createEmployee(createEmployeeRequestBody(UUID.randomUUID(), "John", "Doe", "John Doe", 90000, 30, "Product Manager", "john.doe@example.com", Instant.now(), null)),
            createEmployee(createEmployeeRequestBody(UUID.randomUUID(), "Jane", "Smith", "Jane Smith", 110000, 25, "Data Scientist", "jane.smith@example.com", Instant.now(), null))
        );
        return employees;
    }
    
    public Employee getEmployeeByUuid(UUID uuid) {
        EmployeeRequest request = createEmployeeRequestBody(uuid, "Trevor", "Gross", "Trevor Gross", 100000, 21, "Software Engineer", "grosstrevor000@gmail.com", Instant.now(), null);
        return createEmployee(request);
    }

    public Employee createEmployee(Object requestBody) {
        Employee employee = new EmployeeImpl();
        EmployeeRequest request = (EmployeeRequest) requestBody;

        // Assign values from the request to the employee model
        employee.setUuid(request.getUuid());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFullName());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setContractHireDate(request.getContractHireDate());
        employee.setContractTerminationDate(request.getContractTerminationDate());
        
        return employee;
    }

    private EmployeeRequest createEmployeeRequestBody(UUID uuid, String firstName, String lastName, String fullName, Integer salary, Integer age, String jobTitle, String email, Instant contractHireDate, Instant contractTerminationDate) {
        return new EmployeeRequest(uuid, firstName, lastName, fullName, salary, age, jobTitle, email, contractHireDate, contractTerminationDate);
    }
}