package com.patientservice.patientservice.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.patientservice.patientservice.models.Patient;
import com.patientservice.patientservice.repositories.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List <Patient> getAllPatients() {
        return this.patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return this.patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }

    public Patient addPatient(Patient patient) {
        return this.patientRepository.save(patient);
    } 

}
