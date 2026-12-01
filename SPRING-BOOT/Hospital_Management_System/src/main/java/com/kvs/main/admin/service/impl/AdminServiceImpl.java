
package com.kvs.main.admin.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kvs.main.admin.service.AdminService;
import com.kvs.main.doctor.entity.Doctor;
import com.kvs.main.doctor.repository.DoctorRepository;
import com.kvs.main.patient.entity.Patient;
import com.kvs.main.patient.repository.PatientRepository;
import com.kvs.main.user.dto.CreateUserRequest;
import com.kvs.main.user.dto.UserResponse;
import com.kvs.main.user.entity.Role;
import com.kvs.main.user.entity.User;
import com.kvs.main.user.repository.UserRepository;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    
    private final DoctorRepository doctorRepository;

    public AdminServiceImpl(
            UserRepository userRepository,
            PatientRepository patientRepository,
            PasswordEncoder passwordEncoder,DoctorRepository doctorRepository) {

        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
        this.doctorRepository = doctorRepository;
    }

    // CREATE USER
    @Override
    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Email already registered");
        }

        if (request.getRole() != Role.ADMIN
                && request.getRole() != Role.DOCTOR) {

            throw new IllegalArgumentException(
                    "Admin can create only ADMIN or DOCTOR accounts");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.isEnabled()
        );
    }

    // LINK PATIENT PROFILE WITH USER ACCOUNT
    @Override
    public void linkPatientToUser(Long patientId, Long userId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (user.getRole() != Role.PATIENT) {
            throw new IllegalArgumentException(
                    "Only PATIENT accounts can be linked");
        }

        if (patient.getUser() != null) {
            throw new IllegalArgumentException(
                    "Patient profile is already linked");
        }

        if (patientRepository.findByUserId(userId).isPresent()) {
            throw new IllegalArgumentException(
                    "User is already linked to another patient");
        }

        patient.setUser(user);
        patientRepository.save(patient);
    }

    // RESET DOCTOR PASSWORD
    @Override
    public void resetUserPassword(Long userId, String newPassword) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (user.getRole() != Role.DOCTOR) {
            throw new IllegalArgumentException(
                    "Password reset is allowed only for DOCTOR accounts");
        }

        if (newPassword == null || newPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Password cannot be empty");
        }

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);
    }

 // LINK DOCTOR PROFILE WITH DOCTOR USER ACCOUNT
    @Override
    public void linkDoctorToUser(Long doctorId, Long userId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor profile not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User account not found"));

        // Check user role
        if (user.getRole() != Role.DOCTOR) {
            throw new IllegalArgumentException(
                    "Only DOCTOR accounts can be linked");
        }

        // Check whether doctor is already linked
        if (doctor.getUser() != null) {
            throw new IllegalArgumentException(
                    "Doctor profile is already linked");
        }

        // Check whether user is already linked to another doctor
        if (doctorRepository.findByUserId(userId).isPresent()) {
            throw new IllegalArgumentException(
                    "User is already linked to another doctor");
        }

        doctor.setUser(user);
        doctorRepository.save(doctor);
    }
}
