
package com.example.demo.Controller;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Service.PatientService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // 1. Add a patient
    @PostMapping
    public PatientEntity addPatient(
            @RequestBody PatientEntity patient) {
        return patientService.addPatient(patient);
    }

    // 2. Get all patients
    @GetMapping
    public List<PatientEntity> getAllPatients() {
        return patientService.getAllPatients();
    }

    // 3. Get patient by ID
    @GetMapping("/{id}")
    public PatientEntity getPatientById(
            @PathVariable int id) {
        return patientService.getPatientById(id);
    }

    // 4. Update patient
    @PutMapping("/{id}")
    public PatientEntity updatePatient(
            @PathVariable int id,
            @RequestBody PatientEntity patient) {
        return patientService.updatePatient(id, patient);
    }

    // 5. Delete patient
    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable int id) {
        return patientService.deletePatient(id);
    }

    // 6. Search patients by doctor name
    @GetMapping("/doctor/{doctorName}")
    public List<PatientEntity> getPatientsByDoctor(
            @PathVariable String doctorName) {
        return patientService.getPatientsByDoctor(doctorName);
    }

    // 7. Search patients by disease
    @GetMapping("/disease/{disease}")
    public List<PatientEntity> getPatientsByDisease(
            @PathVariable String disease) {
        return patientService.getPatientsByDisease(disease);
    }

    // 8. Search patients by status
    @GetMapping("/status/{status}")
    public List<PatientEntity> getPatientsByStatus(
            @PathVariable String status) {
        return patientService.getPatientsByStatus(status);
    }

    // 9. Find patients older than a given age
    @GetMapping("/age/above/{age}")
    public List<PatientEntity> getPatientsAboveAge(
            @PathVariable int age) {
        return patientService.getPatientsAboveAge(age);
    }
}
