package com.kvs.main.doctor.service.impl;



import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.kvs.main.common.exception.ResourceNotFoundException;
import com.kvs.main.department.entity.Department;
import com.kvs.main.department.repository.DepartmentRepository;
import com.kvs.main.doctor.dto.DoctorRequest;
import com.kvs.main.doctor.dto.DoctorResponse;
import com.kvs.main.doctor.entity.Doctor;
import com.kvs.main.doctor.repository.DoctorRepository;
import com.kvs.main.doctor.service.DoctorService;

import org.springframework.transaction.annotation.Transactional;
@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorServiceImpl(
            DoctorRepository doctorRepository,
            DepartmentRepository departmentRepository) {

        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    // Convert Entity into Response DTO
    private DoctorResponse mapToResponse(Doctor doctor) {

        return new DoctorResponse(
                doctor.getId(),
                doctor.getDoctorName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getSpecialization(),
                doctor.getExperience(),
                doctor.getDepartment().getId(),
                doctor.getDepartment().getDepartmentName()
        );
    }

    // Create Doctor
    @Override
    public DoctorResponse addDoctor(DoctorRequest request) {

        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Doctor email already exists");
        }

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Department not found with ID: "
                        + request.getDepartmentId()));

        Doctor doctor = new Doctor();

        doctor.setDoctorName(request.getDoctorName());
        doctor.setEmail(request.getEmail());
        doctor.setPhone(request.getPhone());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setExperience(request.getExperience());

        // Set Department Relationship
        doctor.setDepartment(department);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return mapToResponse(savedDoctor);
    }

    // Get All Doctors
    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Doctor By ID
    @Override
    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Doctor not found with ID: " + id));

        return mapToResponse(doctor);
    }

    // Update Doctor
    @Override
    public DoctorResponse updateDoctor(
            Long id, DoctorRequest request) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Doctor not found with ID: " + id));

        if (doctorRepository.existsByEmailAndIdNot(
                request.getEmail(), id)) {

            throw new IllegalArgumentException(
                    "Email already used by another doctor");
        }

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Department not found with ID: "
                        + request.getDepartmentId()));

        doctor.setDoctorName(request.getDoctorName());
        doctor.setEmail(request.getEmail());
        doctor.setPhone(request.getPhone());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setExperience(request.getExperience());

        // Update Department Relationship
        doctor.setDepartment(department);

        Doctor updatedDoctor = doctorRepository.save(doctor);

        return mapToResponse(updatedDoctor);
    }

    // Delete Doctor
    @Override
    public void deleteDoctor(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Doctor not found with ID: " + id));

        try {
            doctorRepository.delete(doctor);
            doctorRepository.flush();

        } catch (DataIntegrityViolationException ex) {

            throw new IllegalArgumentException(
                    "Cannot delete doctor because appointments "
                    + "are associated with this doctor");
        }
    }
}