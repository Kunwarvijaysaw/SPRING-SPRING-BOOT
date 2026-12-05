
package com.kvs.main.patient.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospital.exception.ResourceNotFoundException;
import com.kvs.main.patient.dto.PatientRequest;
import com.kvs.main.patient.dto.PatientResponse;
import com.kvs.main.patient.entity.Patient;
import com.kvs.main.patient.repository.PatientRepository;
import com.kvs.main.patient.service.PatientService;
import com.kvs.main.user.entity.User;
import com.kvs.main.user.repository.UserRepository;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    // Constructor Injection
    public PatientServiceImpl(
            PatientRepository patientRepository,
            UserRepository userRepository) {

        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
    }

    // Convert Entity to Response DTO
    private PatientResponse mapToResponse(Patient patient) {

        return new PatientResponse(
                patient.getId(),
                patient.getPatientName(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getAddress()
        );
    }

    // Create Patient
    @Override
    public PatientResponse addPatient(PatientRequest request) {

        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Patient email already exists");
        }

        Patient patient = new Patient();

        patient.setPatientName(request.getPatientName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());
        patient.setGender(request.getGender());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setAddress(request.getAddress());

        Patient savedPatient = patientRepository.save(patient);

        return mapToResponse(savedPatient);
    }

    // Get All Patients
    @Override
    @Transactional(readOnly = true)
    public List<PatientResponse> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get Patient By ID
    @Override
    @Transactional(readOnly = true)
    public PatientResponse getPatientById(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with ID: " + id));

        return mapToResponse(patient);
    }

    // Update Patient
    @Override
    public PatientResponse updatePatient(
            Long id, PatientRequest request) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with ID: " + id));

        if (patientRepository.existsByEmailAndIdNot(
                request.getEmail(), id)) {

            throw new IllegalArgumentException(
                    "Email already used by another patient");
        }

        patient.setPatientName(request.getPatientName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());
        patient.setGender(request.getGender());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setAddress(request.getAddress());

        Patient updatedPatient = patientRepository.save(patient);

        return mapToResponse(updatedPatient);
    }

    // Delete Patient
    @Override
    public void deletePatient(Long id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient not found with ID: " + id));

        patientRepository.delete(patient);
    }

    // Get Logged-in Patient Profile
    @Override
    @Transactional(readOnly = true)
    public PatientResponse getMyProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Patient patient = patientRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient profile not found"));

        return mapToResponse(patient);
    }


    // Update Logged-in Patient Profile
    @Override
    public PatientResponse updateMyProfile(
            PatientRequest request, String email) {

        // Find logged-in user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // Find only the patient linked to this user
        Patient patient = patientRepository.findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Patient profile not found"));

        // Update allowed profile fields
        patient.setPhone(request.getPhone());
        patient.setGender(request.getGender());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setAddress(request.getAddress());

        Patient updatedPatient = patientRepository.save(patient);

        return mapToResponse(updatedPatient);
    }

}
