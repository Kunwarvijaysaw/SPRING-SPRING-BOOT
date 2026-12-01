package com.kvs.main.doctor.service;

import java.util.List;

import com.kvs.main.doctor.dto.DoctorRequest;
import com.kvs.main.doctor.dto.DoctorResponse;

public interface DoctorService {
	// Create Doctor
    DoctorResponse addDoctor(DoctorRequest request);

    // Get All Doctors
    List<DoctorResponse> getAllDoctors();

    // Get Doctor By ID
    DoctorResponse getDoctorById(Long id);

    // Update Doctor
    DoctorResponse updateDoctor(Long id, DoctorRequest request);

    // Delete Doctor
    void deleteDoctor(Long id);
}
