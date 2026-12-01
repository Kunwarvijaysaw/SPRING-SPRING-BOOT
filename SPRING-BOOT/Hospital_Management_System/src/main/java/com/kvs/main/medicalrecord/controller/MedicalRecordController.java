
package com.kvs.main.medicalrecord.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.kvs.main.medicalrecord.dto.MedicalRecordRequest;
import com.kvs.main.medicalrecord.dto.MedicalRecordResponse;
import com.kvs.main.medicalrecord.service.MedicalRecordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/medical-records")
@CrossOrigin(origins = "*")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(
            MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    // ADMIN AND DOCTOR: CREATE MEDICAL RECORD
    @PostMapping
    public ResponseEntity<MedicalRecordResponse> addMedicalRecord(
            @Valid @RequestBody MedicalRecordRequest request,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        MedicalRecordResponse response =
                medicalRecordService.addMedicalRecord(
                        request, email, role);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ADMIN: GET ALL MEDICAL RECORDS
    @GetMapping
    public ResponseEntity<List<MedicalRecordResponse>>
            getAllMedicalRecords(Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                medicalRecordService.getAllMedicalRecords(email, role));
    }

    // ADMIN, DOCTOR AND PATIENT: GET RECORD BY ID
    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecordResponse>
            getMedicalRecordById(
                    @PathVariable Long id,
                    Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                medicalRecordService.getMedicalRecordById(
                        id, email, role));
    }

    // ADMIN AND DOCTOR: UPDATE MEDICAL RECORD
    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecordResponse>
            updateMedicalRecord(
                    @PathVariable Long id,
                    @Valid @RequestBody MedicalRecordRequest request,
                    Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                medicalRecordService.updateMedicalRecord(
                        id, request, email, role));
    }

    // ADMIN: DELETE MEDICAL RECORD
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicalRecord(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        medicalRecordService.deleteMedicalRecord(id, email, role);

        return ResponseEntity.noContent().build();
    }

    // ADMIN, DOCTOR AND PATIENT: GET RECORDS BY PATIENT ID
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<MedicalRecordResponse>>
            getRecordsByPatientId(
                    @PathVariable Long patientId,
                    Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                medicalRecordService.getRecordsByPatientId(
                        patientId, email, role));
    }

    // PATIENT: GET OWN MEDICAL RECORDS
    @GetMapping("/my-records")
    public ResponseEntity<List<MedicalRecordResponse>>
            getMyMedicalRecords(Authentication authentication) {

        return ResponseEntity.ok(
                medicalRecordService.getMyMedicalRecords(
                        authentication.getName()));
    }

    // GET LOGGED-IN USER ROLE
    private String getUserRole(Authentication authentication) {

        return authentication.getAuthorities()
                .stream()
                .map(authority -> authority.getAuthority())
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> authority.substring(5))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalStateException("User role not found"));
    }
}
