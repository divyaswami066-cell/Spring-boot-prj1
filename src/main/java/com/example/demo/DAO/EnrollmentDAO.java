
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Repository.EnrollmentRepository;

@Repository
public class EnrollmentDAO {

    private final EnrollmentRepository repository;

    public EnrollmentDAO(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public EnrollmentEntity save(EnrollmentEntity enrollment) {
        return repository.save(enrollment);
    }

    public List<EnrollmentEntity> findAll() {
        return repository.findAll();
    }

    public EnrollmentEntity findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public List<EnrollmentEntity> findByCourse(String courseName) {
        return repository.findByCourseNameContainingIgnoreCase(courseName);
    }

    public List<EnrollmentEntity> findByEmail(String email) {
        return repository.findByEmailIgnoreCase(email);
    }

    public List<EnrollmentEntity> findByStatus(String status) {
        return repository.findByEnrollmentStatusIgnoreCase(status);
    }

    public List<EnrollmentEntity> findByEmailAndCourse(
            String email, String courseName) {
        return repository.findByEmailIgnoreCaseAndCourseNameIgnoreCase(
                email, courseName);
    }
}
