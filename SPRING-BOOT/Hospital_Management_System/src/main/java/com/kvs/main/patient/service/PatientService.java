
package com.kvs.main.patient.service;

import java.util.List;

import com.kvs.main.patient.dto.PatientRequest;
import com.kvs.main.patient.dto.PatientResponse;

public interface PatientService {

    // Create Patient
    PatientResponse addPatient(PatientRequest request);

    // Get All Patients
    List<PatientResponse> getAllPatients();

    // Get Patient By ID
    PatientResponse getPatientById(Long id);

    // Update Patient (Admin)
    PatientResponse updatePatient(Long id, PatientRequest request);

    // Delete Patient
    void deletePatient(Long id);

    // Get Logged-in Patient Profile
    PatientResponse getMyProfile(String email);

    // Update Logged-in Patient Profile
    PatientResponse updateMyProfile(PatientRequest request, String email);
}
