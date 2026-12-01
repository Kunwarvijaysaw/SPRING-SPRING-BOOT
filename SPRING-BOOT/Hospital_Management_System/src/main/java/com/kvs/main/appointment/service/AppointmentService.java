
package com.kvs.main.appointment.service;

import java.util.List;

import com.kvs.main.appointment.dto.AppointmentRequest;
import com.kvs.main.appointment.dto.AppointmentResponse;
import com.kvs.main.appointment.dto.PatientAppointmentRequest;

public interface AppointmentService {

    // ADMIN AND DOCTOR: Add appointment
    AppointmentResponse addAppointment(
            AppointmentRequest request, String email, String role);

    // PATIENT: Book own appointment
    AppointmentResponse bookPatientAppointment(
            PatientAppointmentRequest request, String email);

    // ADMIN: Get all appointments
    List<AppointmentResponse> getAllAppointments();

    // Get appointment by ID
    AppointmentResponse getAppointmentById(Long id);

    // Get appointment by ID with role and ownership verification
    AppointmentResponse getAppointmentById(
            Long id, String email, String role);

    // Update appointment
    AppointmentResponse updateAppointment(
            Long id, AppointmentRequest request);

    AppointmentResponse updateAppointment(
            Long id, AppointmentRequest request, String email, String role);

    // Delete appointment
    void deleteAppointment(Long id);

    void deleteAppointment(Long id, String email, String role);

    // PATIENT: Get own appointments
    List<AppointmentResponse> getMyAppointments(String email);

    // DOCTOR: Get assigned appointments
    List<AppointmentResponse> getDoctorAppointments(String email);

    // PATIENT: Cancel own appointment
    AppointmentResponse cancelAppointment(
            Long id, String email, String role);

    // DOCTOR: Confirm own appointment
    AppointmentResponse confirmAppointment(
            Long id, String email, String role);

    // DOCTOR: Complete own appointment
    AppointmentResponse completeAppointment(
            Long id, String email, String role);
}
