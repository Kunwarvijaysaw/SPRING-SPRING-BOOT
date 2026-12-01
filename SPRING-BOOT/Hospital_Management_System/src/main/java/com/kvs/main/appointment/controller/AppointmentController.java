
package com.kvs.main.appointment.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.kvs.main.appointment.dto.AppointmentRequest;
import com.kvs.main.appointment.dto.AppointmentResponse;
import com.kvs.main.appointment.dto.PatientAppointmentRequest;
import com.kvs.main.appointment.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // ADMIN: GET ALL APPOINTMENTS
    @GetMapping
    public ResponseEntity<List<AppointmentResponse>> getAllAppointments() {
        return ResponseEntity.ok(
                appointmentService.getAllAppointments());
    }

    // DOCTOR: GET OWN APPOINTMENTS
    @GetMapping("/my-appointments")
    public ResponseEntity<List<AppointmentResponse>> getDoctorAppointments(
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(
                appointmentService.getDoctorAppointments(
                        userDetails.getUsername()));
    }

    // PATIENT: GET OWN APPOINTMENTS
    @GetMapping("/my-patient-appointments")
    public ResponseEntity<List<AppointmentResponse>> getMyAppointments(
            @AuthenticationPrincipal UserDetails userDetails) {

        return ResponseEntity.ok(
                appointmentService.getMyAppointments(
                        userDetails.getUsername()));
    }

    // PATIENT: BOOK OWN APPOINTMENT
    @PostMapping("/book")
    public ResponseEntity<AppointmentResponse> bookPatientAppointment(
            @Valid @RequestBody PatientAppointmentRequest request,
            Authentication authentication) {

        AppointmentResponse response =
                appointmentService.bookPatientAppointment(
                        request, authentication.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET APPOINTMENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                appointmentService.getAppointmentById(id, email, role));
    }

    // ADMIN AND DOCTOR: CREATE APPOINTMENT
    @PostMapping
    public ResponseEntity<AppointmentResponse> addAppointment(
            @Valid @RequestBody AppointmentRequest request,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                appointmentService.addAppointment(request, email, role));
    }

    // UPDATE APPOINTMENT
    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponse> updateAppointment(
            @PathVariable Long id,
            @RequestBody AppointmentRequest request,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        return ResponseEntity.ok(
                appointmentService.updateAppointment(
                        id, request, email, role));
    }

    // DELETE APPOINTMENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        appointmentService.deleteAppointment(id, email, role);

        return ResponseEntity.noContent().build();
    }

    // DOCTOR: CONFIRM OWN APPOINTMENT
    @PutMapping("/{id}/confirm")
    public ResponseEntity<AppointmentResponse> confirmAppointment(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        AppointmentResponse response =
                appointmentService.confirmAppointment(id, email, role);

        return ResponseEntity.ok(response);
    }

    // DOCTOR: COMPLETE OWN APPOINTMENT
    @PutMapping("/{id}/complete")
    public ResponseEntity<AppointmentResponse> completeAppointment(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        AppointmentResponse response =
                appointmentService.completeAppointment(id, email, role);

        return ResponseEntity.ok(response);
    }

    // PATIENT: CANCEL OWN APPOINTMENT
    @PutMapping("/{id}/cancel")
    public ResponseEntity<AppointmentResponse> cancelAppointment(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();
        String role = getUserRole(authentication);

        AppointmentResponse response =
                appointmentService.cancelAppointment(id, email, role);

        return ResponseEntity.ok(response);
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
