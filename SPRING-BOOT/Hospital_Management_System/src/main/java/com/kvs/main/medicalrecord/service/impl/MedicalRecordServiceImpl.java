
package com.kvs.main.medicalrecord.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kvs.main.appointment.repository.AppointmentRepository;
import com.kvs.main.common.exception.ResourceNotFoundException;
import com.kvs.main.doctor.entity.Doctor;
import com.kvs.main.doctor.repository.DoctorRepository;
import com.kvs.main.medicalrecord.dto.MedicalRecordRequest;
import com.kvs.main.medicalrecord.dto.MedicalRecordResponse;
import com.kvs.main.medicalrecord.entity.MedicalRecord;
import com.kvs.main.medicalrecord.repository.MedicalRecordRepository;
import com.kvs.main.medicalrecord.service.MedicalRecordService;
import com.kvs.main.patient.entity.Patient;
import com.kvs.main.patient.repository.PatientRepository;
import com.kvs.main.user.entity.User;
import com.kvs.main.user.repository.UserRepository;

@Service
@Transactional
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public MedicalRecordServiceImpl(
            MedicalRecordRepository medicalRecordRepository,
            PatientRepository patientRepository,
            UserRepository userRepository,
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository) {

        this.medicalRecordRepository = medicalRecordRepository;
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // CONVERT ENTITY INTO RESPONSE DTO
    private MedicalRecordResponse mapToResponse(MedicalRecord record) {

        return new MedicalRecordResponse(
                record.getId(),
                record.getDiagnosis(),
                record.getTreatment(),
                record.getPrescription(),
                record.getRecordDate(),
                record.getNotes(),
                record.getCreatedAt(),
                record.getPatient().getId(),
                record.getPatient().getPatientName()
        );
    }

    // FIND LOGGED-IN USER
    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email));
    }

    // FIND PATIENT LINKED TO USER
    private Patient getLoggedInPatient(String email) {

        User user = getUser(email);

        return patientRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient profile not found"));
    }

    // CHECK WHETHER DOCTOR HAS AN APPOINTMENT WITH PATIENT
    private void checkDoctorPatientAccess(
            String email, Long patientId) {

        User user = getUser(email);

        Doctor doctor = doctorRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Doctor profile not found"));

        boolean hasAppointment =
                appointmentRepository.findByDoctorId(doctor.getId())
                        .stream()
                        .anyMatch(appointment ->
                                appointment.getPatient().getId()
                                        .equals(patientId));

        if (!hasAppointment) {
            throw new AccessDeniedException(
                    "You cannot access this patient's medical records");
        }
    }

    // CHECK MEDICAL RECORD ACCESS
    private void checkRecordAccess(
            MedicalRecord record, String email, String role) {

        Long patientId = record.getPatient().getId();

        if ("ADMIN".equals(role)) {
            return;
        }

        if ("DOCTOR".equals(role)) {
            checkDoctorPatientAccess(email, patientId);
            return;
        }

        if ("PATIENT".equals(role)) {

            Patient patient = getLoggedInPatient(email);

            if (!patient.getId().equals(patientId)) {
                throw new AccessDeniedException(
                        "You cannot access another patient's medical records");
            }

            return;
        }

        throw new AccessDeniedException("Access denied");
    }

    // CREATE MEDICAL RECORD
    @Override
    public MedicalRecordResponse addMedicalRecord(
            MedicalRecordRequest request,
            String email,
            String role) {

        if (!"ADMIN".equals(role) && !"DOCTOR".equals(role)) {
            throw new AccessDeniedException(
                    "Only ADMIN and DOCTOR can create medical records");
        }

        Patient patient = patientRepository
                .findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: "
                                + request.getPatientId()));

        // Verify doctor has an appointment with this patient
        if ("DOCTOR".equals(role)) {
            checkDoctorPatientAccess(email, patient.getId());
        }

        MedicalRecord record = new MedicalRecord();

        record.setDiagnosis(request.getDiagnosis());
        record.setTreatment(request.getTreatment());
        record.setPrescription(request.getPrescription());
        record.setRecordDate(request.getRecordDate());
        record.setNotes(request.getNotes());
        record.setCreatedAt(LocalDateTime.now());
        record.setPatient(patient);

        MedicalRecord savedRecord =
                medicalRecordRepository.save(record);

        return mapToResponse(savedRecord);
    }

    // ADMIN: GET ALL MEDICAL RECORDS
    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getAllMedicalRecords(
            String email, String role) {

        if (!"ADMIN".equals(role)) {
            throw new AccessDeniedException(
                    "Only ADMIN can view all medical records");
        }

        return medicalRecordRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET MEDICAL RECORD BY ID
    @Override
    @Transactional(readOnly = true)
    public MedicalRecordResponse getMedicalRecordById(
            Long id, String email, String role) {

        MedicalRecord record = medicalRecordRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medical record not found with ID: " + id));

        checkRecordAccess(record, email, role);

        return mapToResponse(record);
    }

    // UPDATE MEDICAL RECORD
    @Override
    public MedicalRecordResponse updateMedicalRecord(
            Long id,
            MedicalRecordRequest request,
            String email,
            String role) {

        if (!"ADMIN".equals(role) && !"DOCTOR".equals(role)) {
            throw new AccessDeniedException(
                    "Only ADMIN and DOCTOR can update medical records");
        }

        MedicalRecord record = medicalRecordRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medical record not found with ID: " + id));

        // Verify access to existing record
        checkRecordAccess(record, email, role);

        Patient patient = patientRepository
                .findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Patient not found with ID: "
                                + request.getPatientId()));

        // Doctor cannot transfer a record to another patient
        if ("DOCTOR".equals(role)) {

            if (!record.getPatient().getId().equals(patient.getId())) {
                throw new AccessDeniedException(
                        "Doctors cannot transfer records to another patient");
            }
        }

        record.setDiagnosis(request.getDiagnosis());
        record.setTreatment(request.getTreatment());
        record.setPrescription(request.getPrescription());
        record.setRecordDate(request.getRecordDate());
        record.setNotes(request.getNotes());

        // ADMIN can change the patient relationship
        if ("ADMIN".equals(role)) {
            record.setPatient(patient);
        }

        // Keep original createdAt unchanged
        MedicalRecord updatedRecord =
                medicalRecordRepository.save(record);

        return mapToResponse(updatedRecord);
    }

    // ADMIN: DELETE MEDICAL RECORD
    @Override
    public void deleteMedicalRecord(
            Long id, String email, String role) {

        if (!"ADMIN".equals(role)) {
            throw new AccessDeniedException(
                    "Only ADMIN can delete medical records");
        }

        MedicalRecord record = medicalRecordRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Medical record not found with ID: " + id));

        medicalRecordRepository.delete(record);
    }

    // GET RECORDS BY PATIENT ID
    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getRecordsByPatientId(
            Long patientId, String email, String role) {

        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFoundException(
                    "Patient not found with ID: " + patientId);
        }

        if ("ADMIN".equals(role)) {
            // Admin can access any patient's records
        } else if ("DOCTOR".equals(role)) {

            checkDoctorPatientAccess(email, patientId);

        } else if ("PATIENT".equals(role)) {

            Patient patient = getLoggedInPatient(email);

            if (!patient.getId().equals(patientId)) {
                throw new AccessDeniedException(
                        "You cannot access another patient's records");
            }

        } else {
            throw new AccessDeniedException("Access denied");
        }

        return medicalRecordRepository.findByPatientId(patientId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // PATIENT: GET OWN MEDICAL RECORDS
    @Override
    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> getMyMedicalRecords(
            String email) {

        Patient patient = getLoggedInPatient(email);

        return medicalRecordRepository.findByPatientId(patient.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
}
