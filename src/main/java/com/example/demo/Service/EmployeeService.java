
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.EmployeeEntity;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    // Add employee
    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        if (employee.getSalary() <= 0) {
            throw new IllegalArgumentException(
                    "Salary must be greater than zero");
        }

        if (employee.getEmail() != null
                && dao.emailExists(employee.getEmail())) {
            throw new IllegalArgumentException(
                    "Email already exists");
        }

        return dao.saveEmployee(employee);
    }

    // Get all employees
    public List<EmployeeEntity> getAllEmployees() {
        return dao.getAllEmployees();
    }

    // Get employee by ID
    public EmployeeEntity getEmployeeById(int id) {
        return dao.getEmployeeById(id);
    }

    // Update employee
    public EmployeeEntity updateEmployee(
            int id, EmployeeEntity employee) {

        if (employee.getSalary() <= 0) {
            throw new IllegalArgumentException(
                    "Salary must be greater than zero");
        }

        EmployeeEntity oldData = dao.getEmployeeById(id);

        if (employee.getEmail() != null
                && !employee.getEmail().equalsIgnoreCase(oldData.getEmail())
                && dao.emailExists(employee.getEmail())) {
            throw new IllegalArgumentException(
                    "Email already exists");
        }

        return dao.updateEmployee(id, employee);
    }

    // Delete employee
    public void deleteEmployee(int id) {
        dao.deleteEmployee(id);
    }

    // Search by department
    public List<EmployeeEntity> getByDepartment(String department) {
        return dao.getByDepartment(department);
    }

    // Search by designation
    public List<EmployeeEntity> getByDesignation(String designation) {
        return dao.getByDesignation(designation);
    }

    // Search by salary
    public List<EmployeeEntity> getBySalaryAbove(double amount) {
        return dao.getBySalaryAbove(amount);
    }
}
