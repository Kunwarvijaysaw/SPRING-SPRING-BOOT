package com.kvs.main.appointment.entity;

import java.time.LocalDateTime;

import com.kvs.main.doctor.entity.Doctor;
import com.kvs.main.patient.entity.Patient;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Aappointments9")
public class Appointment {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private LocalDateTime appointmentDate;

	    @Column(length = 500)
	    private String reason;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private AppointmentStatus status = AppointmentStatus.SCHEDULED;

	    // Many Appointments belong to One Patient
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "patient_id", nullable = false)
	    private Patient patient;

	    // Many Appointments belong to One Doctor
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "doctor_id", nullable = false)
	    private Doctor doctor;

	    // Default Constructor
	    public Appointment() {
	    }

	    // Parameterized Constructor
	    public Appointment(LocalDateTime appointmentDate,
	                       String reason,
	                       AppointmentStatus status) {
	        this.appointmentDate = appointmentDate;
	        this.reason = reason;
	        this.status = status;
	    }

	    // Getters and Setters

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public LocalDateTime getAppointmentDate() {
	        return appointmentDate;
	    }

	    public void setAppointmentDate(LocalDateTime appointmentDate) {
	        this.appointmentDate = appointmentDate;
	    }

	    public String getReason() {
	        return reason;
	    }

	    public void setReason(String reason) {
	        this.reason = reason;
	    }

	    public AppointmentStatus getStatus() {
	        return status;
	    }

	    public void setStatus(AppointmentStatus status) {
	        this.status = status;
	    }

	    public Patient getPatient() {
	        return patient;
	    }

	    public void setPatient(Patient patient) {
	        this.patient = patient;
	    }

	    public Doctor getDoctor() {
	        return doctor;
	    }

	    public void setDoctor(Doctor doctor) {
	        this.doctor = doctor;
	    }
	}