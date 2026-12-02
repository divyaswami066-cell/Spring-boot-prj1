
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity addStudent(StudentEntity student) {
        return dao.saveStudent(student);
    }

    public List<StudentEntity> getAllStud() {
        return dao.getAllStudents();
    }

    public StudentEntity getStudById(int id) {
        return dao.getStudentById(id);
    }

    public void delstudbyid(int id) {
        dao.deleteStudent(id);
    }

    public StudentEntity updateStud(int id, StudentEntity student) {
        return dao.updateStudent(id, student);
    }

    public List<StudentEntity> getByDepartment(String department) {
        return dao.getStudentsByDepartment(department);
    }

    public List<StudentEntity> getByFeeStatus(String status) {
        return dao.getStudentsByFeeStatus(status);
    }
}
