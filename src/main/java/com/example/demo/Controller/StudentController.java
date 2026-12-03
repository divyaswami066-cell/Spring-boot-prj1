package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Service.StudentService;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    public final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Add student
    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    // Get all students
    @GetMapping
    public List<StudentEntity> getStud() {
        return service.getAllStud();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public StudentEntity getById(@PathVariable int id) {
        return service.getStudById(id);
    }

    // Update student
    @PutMapping("/{id}")
    public StudentEntity updStud(
            @PathVariable int id,
            @RequestBody StudentEntity student) {
        return service.updateStud(id, student);
    }

    // Delete student
    @DeleteMapping("/{id}")
    public String deleteStud(@PathVariable int id) {
        service.delstudbyid(id);
        return "Deleted Successfully";
    }

    // Get students by department
    @GetMapping("/department/{department}")
    public List<StudentEntity> getByDepartment(
            @PathVariable String department) {
        return service.getByDepartment(department);
    }

    // Get students by fee status
    @GetMapping("/fee-status/{status}")
    public List<StudentEntity> getByFeeStatus(
            @PathVariable String status) {
        return service.getByFeeStatus(status);
    }
}