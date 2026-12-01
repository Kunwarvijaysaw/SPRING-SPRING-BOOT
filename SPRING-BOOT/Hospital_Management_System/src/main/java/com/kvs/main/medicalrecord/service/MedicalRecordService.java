
package com.kvs.main.medicalrecord.service;

import java.util.List;

import com.kvs.main.medicalrecord.dto.MedicalRecordRequest;
import com.kvs.main.medicalrecord.dto.MedicalRecordResponse;

public interface MedicalRecordService {

    // ADMIN AND DOCTOR: Create medical record
    MedicalRecordResponse addMedicalRecord(
            MedicalRecordRequest request,
            String email,
            String role);

    // ADMIN: Get all medical records
    List<MedicalRecordResponse> getAllMedicalRecords(
            String email,
            String role);

    // ADMIN, DOCTOR AND PATIENT: Get record by ID
    // Ownership and authorization checked in service
    MedicalRecordResponse getMedicalRecordById(
            Long id,
            String email,
            String role);

    // ADMIN AND DOCTOR: Update medical record
    MedicalRecordResponse updateMedicalRecord(
            Long id,
            MedicalRecordRequest request,
            String email,
            String role);

    // ADMIN: Delete medical record
    void deleteMedicalRecord(
            Long id,
            String email,
            String role);

    // ADMIN AND DOCTOR: Get records by patient ID
    // Patient can access only their own records
    List<MedicalRecordResponse> getRecordsByPatientId(
            Long patientId,
            String email,
            String role);

    // PATIENT: Get own medical records
    List<MedicalRecordResponse> getMyMedicalRecords(
            String email);
}
