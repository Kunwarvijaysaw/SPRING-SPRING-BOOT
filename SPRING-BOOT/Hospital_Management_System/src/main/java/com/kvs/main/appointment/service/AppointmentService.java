
package com.kvs.main.appointment.service;

import java.util.List;

import com.kvs.main.appointment.dto.AppointmentRequest;
import com.kvs.main.appointment.dto.AppointmentResponse;
import com.kvs.main.appointment.dto.PatientAppointmentRequest;

public interface AppointmentService {

    AppointmentResponse addAppointment(
            AppointmentRequest request, String email, String role);

    AppointmentResponse bookPatientAppointment(
            PatientAppointmentRequest request, String email);

    List<AppointmentResponse> getAllAppointments();

    AppointmentResponse getAppointmentById(
            Long id, String email, String role);

    AppointmentResponse updateAppointment(
            Long id, AppointmentRequest request, String email, String role);

    void deleteAppointment(Long id, String email, String role);

    List<AppointmentResponse> getMyAppointments(String email);

    List<AppointmentResponse> getDoctorAppointments(String email);

    AppointmentResponse cancelAppointment(
            Long id, String email, String role);

    AppointmentResponse confirmAppointment(
            Long id, String email, String role);

    AppointmentResponse completeAppointment(
            Long id, String email, String role);
}
