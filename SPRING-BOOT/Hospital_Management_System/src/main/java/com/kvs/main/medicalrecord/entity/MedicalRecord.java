package com.kvs.main.medicalrecord.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.kvs.main.patient.entity.Patient;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Amedical_records9")
public class MedicalRecord {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false, length = 200)
	    private String diagnosis;

	    @Column(length = 1000)
	    private String treatment;

	    @Column(length = 1000)
	    private String prescription;

	    private LocalDate recordDate;

	    @Column(length = 1000)
	    private String notes;

	    private LocalDateTime createdAt;

	    // Many Medical Records belong to One Patient
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "patient_id", nullable = false)
	    private Patient patient;

	    // Default Constructor
	    public MedicalRecord() {
	    }

	    // Parameterized Constructor
	    public MedicalRecord(String diagnosis,
	                         String treatment,
	                         String prescription,
	                         LocalDate recordDate,
	                         String notes) {

	        this.diagnosis = diagnosis;
	        this.treatment = treatment;
	        this.prescription = prescription;
	        this.recordDate = recordDate;
	        this.notes = notes;
	    }

	    // Getters and Setters

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getDiagnosis() {
	        return diagnosis;
	    }

	    public void setDiagnosis(String diagnosis) {
	        this.diagnosis = diagnosis;
	    }

	    public String getTreatment() {
	        return treatment;
	    }

	    public void setTreatment(String treatment) {
	        this.treatment = treatment;
	    }

	    public String getPrescription() {
	        return prescription;
	    }

	    public void setPrescription(String prescription) {
	        this.prescription = prescription;
	    }

	    public LocalDate getRecordDate() {
	        return recordDate;
	    }

	    public void setRecordDate(LocalDate recordDate) {
	        this.recordDate = recordDate;
	    }

	    public String getNotes() {
	        return notes;
	    }

	    public void setNotes(String notes) {
	        this.notes = notes;
	    }

	    public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }

	    public void setCreatedAt(LocalDateTime createdAt) {
	        this.createdAt = createdAt;
	    }

	    public Patient getPatient() {
	        return patient;
	    }

	    public void setPatient(Patient patient) {
	        this.patient = patient;
	    }
	}