package com.patientservice.patientservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.patientservice.patientservice.models.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

}
