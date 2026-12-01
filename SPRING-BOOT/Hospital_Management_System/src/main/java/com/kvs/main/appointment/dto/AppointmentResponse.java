package com.kvs.main.appointment.dto;

import java.time.LocalDateTime;

import com.kvs.main.appointment.entity.AppointmentStatus;

public class AppointmentResponse {

    private Long id;

    private LocalDateTime appointmentDate;

    private String reason;

    private AppointmentStatus status;

    private Long patientId;

    private String patientName;

    private Long doctorId;

    private String doctorName;

    public AppointmentResponse() {
    }

    public AppointmentResponse(
            Long id,
            LocalDateTime appointmentDate,
            String reason,
            AppointmentStatus status,
            Long patientId,
            String patientName,
            Long doctorId,
            String doctorName) {

        this.id = id;
        this.appointmentDate = appointmentDate;
        this.reason = reason;
        this.status = status;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public String getReason() {
        return reason;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public Long getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }
}
