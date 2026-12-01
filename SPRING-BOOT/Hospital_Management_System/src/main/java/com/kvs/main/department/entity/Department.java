package com.kvs.main.department.entity;

import java.util.ArrayList;
import java.util.List;

import com.kvs.main.doctor.entity.Doctor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Adepartments9")
public class Department {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String departmentName;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean active = true;

    // One Department has many Doctors.........!
    @OneToMany(
        mappedBy = "department",
        fetch = FetchType.LAZY
    )
    private List<Doctor> doctors = new ArrayList<>();

    // Default Constructor................!
    public Department() {
    }

    // Parameterized Constructor...............!
    public Department(String departmentName, String description) {
        this.departmentName = departmentName;
        this.description = description;
    }

    // Getters and Setters...........!

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<Doctor> doctors) {
        this.doctors = doctors;
    }
}