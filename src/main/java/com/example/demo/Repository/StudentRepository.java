
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.StudentEntity;

@Repository
public interface StudentRepository
        extends JpaRepository<StudentEntity, Integer> {

    List<StudentEntity> findByDepartmentIgnoreCase(String department);

    List<StudentEntity> findByFeeStatusIgnoreCase(String feeStatus);
}
