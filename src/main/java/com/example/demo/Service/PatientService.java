package com.example.demo.Service;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Model.PatientEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientDAO patientDAO;

    public PatientService(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    private void validatePatient(PatientEntity patient) {

        if (patient.getPatientName() == null
                || patient.getPatientName().isBlank()) {
            throw new IllegalArgumentException(
                    "Patient name is required");
        }

        if (patient.getAge() < 0 || patient.getAge() > 130) {
            throw new IllegalArgumentException(
                    "Age must be between 0 and 130");
        }
    }

    public PatientEntity addPatient(PatientEntity patient) {
        validatePatient(patient);
        return patientDAO.save(patient);
    }

    public List<PatientEntity> getAllPatients() {
        return patientDAO.findAll();
    }

    public PatientEntity getPatientById(int id) {
        return patientDAO.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));
    }

    public PatientEntity updatePatient(
            int id, PatientEntity updatedPatient) {

        PatientEntity existingPatient = getPatientById(id);

        validatePatient(updatedPatient);

        existingPatient.setPatientName(
                updatedPatient.getPatientName());
        existingPatient.setAge(updatedPatient.getAge());
        existingPatient.setGender(updatedPatient.getGender());
        existingPatient.setPhoneNumber(
                updatedPatient.getPhoneNumber());
        existingPatient.setDisease(updatedPatient.getDisease());
        existingPatient.setDoctorName(
                updatedPatient.getDoctorName());
        existingPatient.setAdmissionDate(
                updatedPatient.getAdmissionDate());
        existingPatient.setRoomNumber(
                updatedPatient.getRoomNumber());
        existingPatient.setPatientStatus(
                updatedPatient.getPatientStatus());

        return patientDAO.save(existingPatient);
    }

    public String deletePatient(int id) {
        getPatientById(id);
        patientDAO.deleteById(id);
        return "Patient deleted successfully";
    }

    public List<PatientEntity> getPatientsByDoctor(String doctor) {
        return patientDAO.findByDoctorName(doctor);
    }

    public List<PatientEntity> getPatientsByDisease(String disease) {
        return patientDAO.findByDisease(disease);
    }

    public List<PatientEntity> getPatientsByStatus(String status) {
        return patientDAO.findByPatientStatus(status);
    }

    public List<PatientEntity> getPatientsAboveAge(int age) {
        return patientDAO.findByAgeAbove(age);
    }
}