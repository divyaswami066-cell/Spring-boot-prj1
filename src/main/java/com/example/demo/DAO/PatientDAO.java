package com.example.demo.DAO;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Repository.PatientRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PatientDAO {

    private final PatientRepository patientRepository;

    public PatientDAO(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public PatientEntity save(PatientEntity patient) {
        return patientRepository.save(patient);
    }

    public List<PatientEntity> findAll() {
        return patientRepository.findAll();
    }

    public Optional<PatientEntity> findById(int id) {
        return patientRepository.findById(id);
    }

    public void deleteById(int id) {
        patientRepository.deleteById(id);
    }

    public List<PatientEntity> findByDoctorName(String doctorName) {
        return patientRepository
                .findByDoctorNameContainingIgnoreCase(doctorName);
    }

    public List<PatientEntity> findByDisease(String disease) {
        return patientRepository
                .findByDiseaseContainingIgnoreCase(disease);
    }

    public List<PatientEntity> findByPatientStatus(String status) {
        return patientRepository.findByPatientStatusIgnoreCase(status);
    }

    public List<PatientEntity> findByAgeAbove(int age) {
        return patientRepository.findByAgeGreaterThan(age);
    }
}