package com.employee.employeeManagerHrRESTAPI;


import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    // In-memory storage (NO DATABASE)
    private List<Employee> employees = new ArrayList<>();

    // CREATE - Add Employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return employee;
    }

    // READ - Get All Employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // READ - Get Employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    // UPDATE - Update Employee
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id,
                                   @RequestBody Employee updatedEmployee) {

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setName(updatedEmployee.getName());
                emp.setRole(updatedEmployee.getRole());
                emp.setSalary(updatedEmployee.getSalary());
                return emp;
            }
        }
        return null;
    }

    // DELETE - Remove Employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        boolean removed = employees.removeIf(emp -> emp.getId() == id);
        return removed ? "Employee Deleted Successfully" : "Employee Not Found";
    }
}
