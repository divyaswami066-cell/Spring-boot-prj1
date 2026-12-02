package com.example.demo.Repository;

import com.example.demo.Model.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PatientRepository
        extends JpaRepository<PatientEntity, Integer> {

    List<PatientEntity> findByDoctorNameContainingIgnoreCase(
            String doctorName);

    List<PatientEntity> findByDiseaseContainingIgnoreCase(
            String disease);

    List<PatientEntity> findByPatientStatusIgnoreCase(
            String patientStatus);

    List<PatientEntity> findByAgeGreaterThan(int age);
}