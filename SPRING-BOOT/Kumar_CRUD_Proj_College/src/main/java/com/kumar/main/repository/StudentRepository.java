package com.kumar.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.main.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
