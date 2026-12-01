package com.kvs.main.doctor.dto;

public class DoctorResponse {

    private Long id;
    private String doctorName;
    private String email;
    private String phone;
    private String specialization;
    private int experience;

    private Long departmentId;
    private String departmentName;

    public DoctorResponse() {
    }

    public DoctorResponse(Long id, String doctorName,
            String email, String phone,
            String specialization, int experience,
            Long departmentId, String departmentName) {

        this.id = id;
        this.doctorName = doctorName;
        this.email = email;
        this.phone = phone;
        this.specialization = specialization;
        this.experience = experience;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Long getId() {
        return id;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getExperience() {
        return experience;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
