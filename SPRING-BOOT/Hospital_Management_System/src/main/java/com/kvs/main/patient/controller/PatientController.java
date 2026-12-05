
package com.kvs.main.patient.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kvs.main.patient.dto.PatientRequest;
import com.kvs.main.patient.dto.PatientResponse;
import com.kvs.main.patient.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // GET LOGGED-IN PATIENT PROFILE
    @GetMapping("/me")
    public ResponseEntity<PatientResponse> getMyProfile(
            @AuthenticationPrincipal UserDetails userDetails) {

        PatientResponse response =
                patientService.getMyProfile(
                        userDetails.getUsername());

        return ResponseEntity.ok(response);
    }

    // UPDATE LOGGED-IN PATIENT PROFILE
    @PutMapping("/me")
    public ResponseEntity<PatientResponse> updateMyProfile(
            @Valid @RequestBody PatientRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        PatientResponse response =
                patientService.updateMyProfile(
                        request,
                        userDetails.getUsername());

        return ResponseEntity.ok(response);
    }

    // CREATE PATIENT
    @PostMapping
    public ResponseEntity<PatientResponse> addPatient(
            @Valid @RequestBody PatientRequest request) {

        PatientResponse response =
                patientService.addPatient(request);

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }

    // GET ALL PATIENTS
    @GetMapping
    public ResponseEntity<List<PatientResponse>> getAllPatients() {

        return ResponseEntity.ok(
                patientService.getAllPatients());
    }

    // GET PATIENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getPatientById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                patientService.getPatientById(id));
    }

    // UPDATE PATIENT (ADMIN)
    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequest request) {

        return ResponseEntity.ok(
                patientService.updatePatient(id, request));
    }

    // DELETE PATIENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(
            @PathVariable Long id) {

        patientService.deletePatient(id);

        return ResponseEntity.noContent().build();
    }
}
