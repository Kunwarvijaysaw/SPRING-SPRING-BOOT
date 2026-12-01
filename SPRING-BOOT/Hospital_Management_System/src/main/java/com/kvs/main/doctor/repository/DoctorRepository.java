
package com.kvs.main.doctor.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kvs.main.doctor.entity.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    // Find Doctor profile using email
    Optional<Doctor> findByEmail(String email);

    // Find Doctor profile using linked User ID
    Optional<Doctor> findByUserId(Long userId);
}
