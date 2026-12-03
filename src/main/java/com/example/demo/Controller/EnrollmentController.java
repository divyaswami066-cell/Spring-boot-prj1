
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.EnrollmentEntity;
import com.example.demo.Service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public EnrollmentEntity addEnrollment(
            @RequestBody EnrollmentEntity enrollment) {
        return service.addEnrollment(enrollment);
    }

    @GetMapping
    public List<EnrollmentEntity> getAllEnrollments() {
        return service.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public EnrollmentEntity getEnrollmentById(
            @PathVariable Integer id) {
        return service.getEnrollmentById(id);
    }

    @PutMapping("/{id}")
    public EnrollmentEntity updateEnrollment(
            @PathVariable Integer id,
            @RequestBody EnrollmentEntity enrollment) {
        return service.updateEnrollment(id, enrollment);
    }

    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Integer id) {
        return service.deleteEnrollment(id);
    }

    @GetMapping("/course/{courseName}")
    public List<EnrollmentEntity> getByCourse(
            @PathVariable String courseName) {
        return service.getByCourse(courseName);
    }

    @GetMapping("/student/{email}")
    public List<EnrollmentEntity> getByEmail(
            @PathVariable String email) {
        return service.getByEmail(email);
    }

    @GetMapping("/status/{status}")
    public List<EnrollmentEntity> getByStatus(
            @PathVariable String status) {
        return service.getByStatus(status);
    }

    @GetMapping("/pending-fees")
    public List<EnrollmentEntity> getPendingFees() {
        return service.getPendingFees();
    }
}
