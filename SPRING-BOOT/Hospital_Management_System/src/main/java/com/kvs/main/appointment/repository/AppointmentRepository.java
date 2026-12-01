
package com.kvs.main.appointment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kvs.main.appointment.entity.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Find appointments belonging to a patient
    List<Appointment> findByPatientId(Long patientId);

    // Find appointments assigned to a doctor
    List<Appointment> findByDoctorId(Long doctorId);
}
