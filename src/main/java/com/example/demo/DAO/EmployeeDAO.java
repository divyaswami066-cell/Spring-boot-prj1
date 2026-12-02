
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Repository.EmployeeRepository;

@Component
public class EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add employee
    public EmployeeEntity saveEmployee(EmployeeEntity employee) {
        return repository.save(employee);
    }

    // Get all employees
    public List<EmployeeEntity> getAllEmployees() {
        return repository.findAll();
    }

    // Get employee by ID
    public EmployeeEntity getEmployeeById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // Delete employee by ID
    public void deleteEmployee(int id) {
        repository.deleteById(id);
    }

    // Update employee
    public EmployeeEntity updateEmployee(
            int id, EmployeeEntity employee) {

        EmployeeEntity oldData =
                repository.findById(id).orElseThrow();

        oldData.setEmployeeName(employee.getEmployeeName());
        oldData.setEmail(employee.getEmail());
        oldData.setPhoneNumber(employee.getPhoneNumber());
        oldData.setDesignation(employee.getDesignation());
        oldData.setDepartment(employee.getDepartment());
        oldData.setSalary(employee.getSalary());
        oldData.setJoiningDate(employee.getJoiningDate());
        oldData.setEmploymentStatus(employee.getEmploymentStatus());

        return repository.save(oldData);
    }

    // Search by department
    public List<EmployeeEntity> getByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    // Search by designation
    public List<EmployeeEntity> getByDesignation(String designation) {
        return repository.findByDesignationContainingIgnoreCase(
                designation);
    }

    // Search by salary
    public List<EmployeeEntity> getBySalaryAbove(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    // Check duplicate email
    public boolean emailExists(String email) {
        return repository.existsByEmailIgnoreCase(email);
    }
}
