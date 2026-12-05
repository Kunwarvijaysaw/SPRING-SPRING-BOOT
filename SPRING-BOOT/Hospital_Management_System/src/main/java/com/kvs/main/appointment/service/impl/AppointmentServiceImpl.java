
package com.kvs.main.appointment.service.impl;

import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kvs.main.appointment.dto.AppointmentRequest;
import com.kvs.main.appointment.dto.AppointmentResponse;
import com.kvs.main.appointment.dto.PatientAppointmentRequest;
import com.kvs.main.appointment.entity.Appointment;
import com.kvs.main.appointment.entity.AppointmentStatus;
import com.kvs.main.appointment.repository.AppointmentRepository;
import com.kvs.main.appointment.service.AppointmentService;
import com.kvs.main.common.exception.ResourceNotFoundException;
import com.kvs.main.doctor.entity.Doctor;
import com.kvs.main.doctor.repository.DoctorRepository;
import com.kvs.main.patient.entity.Patient;
import com.kvs.main.patient.repository.PatientRepository;
import com.kvs.main.user.entity.User;
import com.kvs.main.user.repository.UserRepository;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;

    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository,
            UserRepository userRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
    }

    // CONVERT ENTITY INTO RESPONSE DTO
    private AppointmentResponse mapToResponse(Appointment appointment) {

        return new AppointmentResponse(
                appointment.getId(),
                appointment.getAppointmentDate(),
                appointment.getReason(),
                appointment.getStatus(),
                appointment.getPatient().getId(),
                appointment.getPatient().getPatientName(),
                appointment.getDoctor().getId(),
                appointment.getDoctor().getDoctorName()
        );
    }

    // CHECK APPOINTMENT OWNERSHIP
    private void checkAppointmentAccess(
            Appointment appointment, String email, String role) {

        if ("ADMIN".equals(role)) {
            return;
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found"));

        if ("DOCTOR".equals(role)) {

            Doctor doctor = doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Doctor profile not found"));

            if (!appointment.getDoctor().getId().equals(doctor.getId())) {
                throw new AccessDeniedException(
                        "You cannot access another doctor's appointment");
            }

        } else if ("PATIENT".equals(role)) {

            Patient patient = patientRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Patient profile not found"));

            if (!appointment.getPatient().getId().equals(patient.getId())) {
                throw new AccessDeniedException(
                        "You cannot access another patient's appointment");
            }

        } else {
            throw new AccessDeniedException("Access denied");
        }
    }

    // ADMIN AND DOCTOR: CREATE APPOINTMENT
    @Override
    public AppointmentResponse addAppointment(
            AppointmentRequest request, String email, String role) {

        Doctor doctor;

        if ("ADMIN".equals(role)) {

            doctor = doctorRepository.findById(request.getDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Doctor not found with ID: " + request.getDoctorId()));

        } else if ("DOCTOR".equals(role)) {

            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "User not found"));

            doctor = doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Doctor profile not found"));

            if (!doctor.getId().equals(request.getDoctorId())) {
                throw new AccessDeniedException(
                        "Doctor can create appointments only for their own profile");
            }

        } else {
            throw new AccessDeniedException(
                    "Only ADMIN and DOCTOR can create appointments");
        }

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: " + request.getPatientId()));

        Appointment appointment = new Appointment();

        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setReason(request.getReason());

        // New appointments always start as SCHEDULED
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return mapToResponse(appointmentRepository.save(appointment));
    }

    // PATIENT: BOOK OWN APPOINTMENT
    @Override
    public AppointmentResponse bookPatientAppointment(
            PatientAppointmentRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email));

        Patient patient = patientRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient profile not found for: " + email));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor not found with ID: " + request.getDoctorId()));

        Appointment appointment = new Appointment();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setReason(request.getReason());
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        return mapToResponse(appointmentRepository.save(appointment));
    }

    // ADMIN: GET ALL APPOINTMENTS
    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getAllAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // SECURE GET APPOINTMENT BY ID
    @Override
    @Transactional(readOnly = true)
    public AppointmentResponse getAppointmentById(
            Long id, String email, String role) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));

        checkAppointmentAccess(appointment, email, role);

        return mapToResponse(appointment);
    }

    // SECURE UPDATE APPOINTMENT
    @Override
    public AppointmentResponse updateAppointment(
            Long id, AppointmentRequest request,
            String email, String role) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));

        checkAppointmentAccess(appointment, email, role);

        if ("PATIENT".equals(role)) {
            throw new AccessDeniedException(
                    "Patients cannot update appointments");
        }

        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setReason(request.getReason());

        if (request.getStatus() != null) {
            appointment.setStatus(request.getStatus());
        }

        // Only ADMIN can change patient and doctor
        if ("ADMIN".equals(role)) {

            Patient patient = patientRepository.findById(request.getPatientId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Patient not found"));

            Doctor doctor = doctorRepository.findById(request.getDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Doctor not found"));

            appointment.setPatient(patient);
            appointment.setDoctor(doctor);
        }

        return mapToResponse(appointmentRepository.save(appointment));
    }

    // SECURE DELETE APPOINTMENT
    @Override
    public void deleteAppointment(Long id, String email, String role) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));

        checkAppointmentAccess(appointment, email, role);

        if ("PATIENT".equals(role)) {
            throw new AccessDeniedException(
                    "Patients cannot delete appointments");
        }

        appointmentRepository.delete(appointment);
    }

    // PATIENT: GET OWN APPOINTMENTS
    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getMyAppointments(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email));

        Patient patient = patientRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient profile not found"));

        return appointmentRepository.findByPatientId(patient.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // DOCTOR: GET ASSIGNED APPOINTMENTS
    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getDoctorAppointments(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email));

        Doctor doctor = doctorRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor profile not found for user: " + email));

        return appointmentRepository.findByDoctorId(doctor.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // PATIENT: CANCEL OWN APPOINTMENT
    @Override
    public AppointmentResponse cancelAppointment(
            Long id, String email, String role) {

        if (!"PATIENT".equals(role)) {
            throw new AccessDeniedException(
                    "Only patients can cancel appointments");
        }

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));

        checkAppointmentAccess(appointment, email, role);

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new IllegalStateException(
                    "Only scheduled appointments can be cancelled");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        return mapToResponse(appointmentRepository.save(appointment));
    }

    // DOCTOR: CONFIRM OWN APPOINTMENT
    @Override
    public AppointmentResponse confirmAppointment(
            Long id, String email, String role) {

        if (!"DOCTOR".equals(role)) {
            throw new AccessDeniedException(
                    "Only doctors can confirm appointments");
        }

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));

        checkAppointmentAccess(appointment, email, role);

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new IllegalStateException(
                    "Only scheduled appointments can be confirmed");
        }

        appointment.setStatus(AppointmentStatus.CONFIRMED);

        return mapToResponse(appointmentRepository.save(appointment));
    }

    // DOCTOR: COMPLETE OWN APPOINTMENT
    @Override
    public AppointmentResponse completeAppointment(
            Long id, String email, String role) {

        if (!"DOCTOR".equals(role)) {
            throw new AccessDeniedException(
                    "Only doctors can complete appointments");
        }

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Appointment not found with ID: " + id));

        checkAppointmentAccess(appointment, email, role);

        if (appointment.getStatus() != AppointmentStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Only confirmed appointments can be completed");
        }

        appointment.setStatus(AppointmentStatus.COMPLETED);

        return mapToResponse(appointmentRepository.save(appointment));
    }
}
