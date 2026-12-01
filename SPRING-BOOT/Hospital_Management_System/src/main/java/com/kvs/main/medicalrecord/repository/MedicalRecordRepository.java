package com.kvs.main.medicalrecord.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kvs.main.medicalrecord.entity.MedicalRecord;

@Repository
public interface MedicalRecordRepository
        extends JpaRepository<MedicalRecord, Long> {

    // Find medical records by patient ID
    List<MedicalRecord> findByPatientId(Long patientId);

}