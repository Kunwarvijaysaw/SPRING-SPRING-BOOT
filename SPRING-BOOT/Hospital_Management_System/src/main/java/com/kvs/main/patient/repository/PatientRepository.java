package com.kvs.main.patient.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kvs.main.patient.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

	 boolean existsByEmail(String email);

	    boolean existsByEmailAndIdNot(String email, Long id);
	    
	    Optional<Patient> findByUserId(Long userId);
}
