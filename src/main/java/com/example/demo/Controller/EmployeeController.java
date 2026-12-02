
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    public final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Add employee
    @PostMapping
    public EmployeeEntity addEmployee(
            @RequestBody EmployeeEntity employee) {
        return service.addEmployee(employee);
    }

    // Get all employees
    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return service.getAllEmployees();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public EmployeeEntity getById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }

    // Update employee
    @PutMapping("/{id}")
    public EmployeeEntity updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeEntity employee) {
        return service.updateEmployee(id, employee);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        service.deleteEmployee(id);
        return "Deleted Successfully";
    }

    // Search by department
    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getByDepartment(
            @PathVariable String department) {
        return service.getByDepartment(department);
    }

    // Search by designation
    @GetMapping("/designation/{designation}")
    public List<EmployeeEntity> getByDesignation(
            @PathVariable String designation) {
        return service.getByDesignation(designation);
    }

    // Search by salary above amount
    @GetMapping("/salary/above/{amount}")
    public List<EmployeeEntity> getBySalaryAbove(
            @PathVariable double amount) {
        return service.getBySalaryAbove(amount);
    }
}
