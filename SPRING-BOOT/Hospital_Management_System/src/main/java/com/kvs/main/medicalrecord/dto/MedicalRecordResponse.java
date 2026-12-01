package com.kvs.main.medicalrecord.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MedicalRecordResponse {

    private Long id;
    private String diagnosis;
    private String treatment;
    private String prescription;
    private LocalDate recordDate;
    private String notes;
    private LocalDateTime createdAt;

    private Long patientId;
    private String patientName;

    public MedicalRecordResponse() {
    }

    public MedicalRecordResponse(
            Long id,
            String diagnosis,
            String treatment,
            String prescription,
            LocalDate recordDate,
            String notes,
            LocalDateTime createdAt,
            Long patientId,
            String patientName) {

        this.id = id;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.prescription = prescription;
        this.recordDate = recordDate;
        this.notes = notes;
        this.createdAt = createdAt;
        this.patientId = patientId;
        this.patientName = patientName;
    }

    public Long getId() {
        return id;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getPrescription() {
        return prescription;
    }

    public LocalDate getRecordDate() {
        return recordDate;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Long getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }
}