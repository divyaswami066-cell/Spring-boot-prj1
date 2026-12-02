
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    // Insert a new student
    public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }

    // Read all students
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    // Read student by ID
    public StudentEntity getStudentById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // Delete student by ID
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    // Update student
    public StudentEntity updateStudent(int id, StudentEntity student) {
        StudentEntity oldData = repository.findById(id).orElseThrow();

        oldData.setStudentName(student.getStudentName());
        oldData.setEmail(student.getEmail());
        oldData.setPhoneNumber(student.getPhoneNumber());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmissionDate(student.getAdmissionDate());
        oldData.setFeeStatus(student.getFeeStatus());

        return repository.save(oldData);
    }

    // Search by department
    public List<StudentEntity> getStudentsByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    // Search by fee status
    public List<StudentEntity> getStudentsByFeeStatus(String status) {
        return repository.findByFeeStatusIgnoreCase(status);
    }
}
