
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.EmployeeEntity;

@Repository
public interface EmployeeRepository
        extends JpaRepository<EmployeeEntity, Integer> {

    List<EmployeeEntity> findByDepartmentIgnoreCase(String department);

    List<EmployeeEntity> findByDesignationContainingIgnoreCase(
            String designation);

    List<EmployeeEntity> findBySalaryGreaterThan(double amount);

    boolean existsByEmailIgnoreCase(String email);
}
