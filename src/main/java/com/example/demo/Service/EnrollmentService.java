
package com.example.demo.Service;

import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.DAO.EnrollmentDAO;
import com.example.demo.Model.EnrollmentEntity;

@Service
public class EnrollmentService {

    private final EnrollmentDAO dao;

    private static final Set<String> STATUSES =
            Set.of("ACTIVE", "COMPLETED", "CANCELLED");

    public EnrollmentService(EnrollmentDAO dao) {
        this.dao = dao;
    }

    public EnrollmentEntity addEnrollment(EnrollmentEntity enrollment) {
        validateEnrollment(enrollment);

        if (enrollment.getEnrollmentStatus() == null
                || enrollment.getEnrollmentStatus().isBlank()) {
            enrollment.setEnrollmentStatus("ACTIVE");
        }

        validateStatus(enrollment.getEnrollmentStatus());

        checkDuplicate(enrollment, null);

        enrollment.setId(null);
        enrollment.setEnrollmentStatus(
                enrollment.getEnrollmentStatus().toUpperCase());

        return dao.save(enrollment);
    }

    public List<EnrollmentEntity> getAllEnrollments() {
        return dao.findAll();
    }

    public EnrollmentEntity getEnrollmentById(Integer id) {
        EnrollmentEntity enrollment = dao.findById(id);

        if (enrollment == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Enrollment not found");
        }

        return enrollment;
    }

    public EnrollmentEntity updateEnrollment(
            Integer id, EnrollmentEntity newEnrollment) {

        EnrollmentEntity existing = getEnrollmentById(id);

        validateEnrollment(newEnrollment);

        if (newEnrollment.getEnrollmentStatus() == null
                || newEnrollment.getEnrollmentStatus().isBlank()) {
            newEnrollment.setEnrollmentStatus("ACTIVE");
        }

        validateStatus(newEnrollment.getEnrollmentStatus());
        checkDuplicate(newEnrollment, id);

        existing.setStudentName(newEnrollment.getStudentName());
        existing.setEmail(newEnrollment.getEmail());
        existing.setCourseName(newEnrollment.getCourseName());
        existing.setTrainerName(newEnrollment.getTrainerName());
        existing.setCourseFee(newEnrollment.getCourseFee());
        existing.setAmountPaid(newEnrollment.getAmountPaid());
        existing.setEnrollmentDate(newEnrollment.getEnrollmentDate());
        existing.setEnrollmentStatus(
                newEnrollment.getEnrollmentStatus().toUpperCase());

        return dao.save(existing);
    }

    public String deleteEnrollment(Integer id) {
        getEnrollmentById(id);
        dao.deleteById(id);
        return "Enrollment deleted successfully";
    }

    public List<EnrollmentEntity> getByCourse(String courseName) {
        return dao.findByCourse(courseName);
    }

    public List<EnrollmentEntity> getByEmail(String email) {
        return dao.findByEmail(email);
    }

    public List<EnrollmentEntity> getByStatus(String status) {
        validateStatus(status);
        return dao.findByStatus(status.toUpperCase());
    }

    public List<EnrollmentEntity> getPendingFees() {
        return dao.findAll().stream()
                .filter(e -> e.getPendingFees() != null
                        && e.getPendingFees() > 0)
                .toList();
    }

    private void validateEnrollment(EnrollmentEntity enrollment) {
        if (enrollment == null
                || enrollment.getStudentName() == null
                || enrollment.getStudentName().isBlank()
                || enrollment.getEmail() == null
                || enrollment.getEmail().isBlank()
                || enrollment.getCourseName() == null
                || enrollment.getCourseName().isBlank()
                || enrollment.getTrainerName() == null
                || enrollment.getTrainerName().isBlank()
                || enrollment.getEnrollmentDate() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Student name, email, course, trainer and date are required");
        }

        if (enrollment.getCourseFee() == null
                || !Double.isFinite(enrollment.getCourseFee())
                || enrollment.getCourseFee() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Course fee must be greater than zero");
        }

        if (enrollment.getAmountPaid() == null
                || !Double.isFinite(enrollment.getAmountPaid())
                || enrollment.getAmountPaid() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount paid cannot be negative");
        }

        if (enrollment.getAmountPaid() > enrollment.getCourseFee()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount paid cannot exceed course fee");
        }
    }

    private void checkDuplicate(
            EnrollmentEntity enrollment, Integer excludeId) {

        List<EnrollmentEntity> matches =
                dao.findByEmailAndCourse(
                        enrollment.getEmail(),
                        enrollment.getCourseName());

        for (EnrollmentEntity match : matches) {
            if (excludeId == null || !match.getId().equals(excludeId)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "This student is already enrolled in this course");
            }
        }
    }

    private void validateStatus(String status) {
        if (status == null
                || !STATUSES.contains(status.toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be ACTIVE, COMPLETED or CANCELLED");
        }
    }
}
