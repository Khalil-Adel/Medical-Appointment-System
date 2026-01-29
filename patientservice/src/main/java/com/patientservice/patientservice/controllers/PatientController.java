package com.patientservice.patientservice.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.patientservice.patientservice.models.Patient;
import com.patientservice.patientservice.services.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;  

    // Read all: GET /patients
    @GetMapping 
    public ResponseEntity<List<Patient>> showAllPatients() {
        List<Patient> patients = this.patientService.getAllPatients();
        return new ResponseEntity<>(patients, HttpStatus.OK);
    }

    // Read one: GET /patients/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Patient retrievedPatient = this.patientService.getPatientById(id);
        return new ResponseEntity<>(retrievedPatient, HttpStatus.OK);
    }

    // Create: POST /patients
    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient) {
        Patient newedPatient = this.patientService.addPatient(patient);
        return new ResponseEntity<>(newedPatient, HttpStatus.CREATED);
    }


}
