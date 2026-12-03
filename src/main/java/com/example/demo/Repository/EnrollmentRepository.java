
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.EnrollmentEntity;

public interface EnrollmentRepository
        extends JpaRepository<EnrollmentEntity, Integer> {

    List<EnrollmentEntity> findByCourseNameContainingIgnoreCase(
            String courseName);

    List<EnrollmentEntity> findByEmailIgnoreCase(String email);

    List<EnrollmentEntity> findByEnrollmentStatusIgnoreCase(
            String enrollmentStatus);

    List<EnrollmentEntity> findByEmailIgnoreCaseAndCourseNameIgnoreCase(
            String email, String courseName);
}
