package com.kvs.main.department.dto;

public class DepartmentResponse {

    private Long id;
    private String departmentName;
    private String description;
    private boolean active;
    private int totalDoctors;

    public DepartmentResponse() {
    }

    public DepartmentResponse(
            Long id,
            String departmentName,
            String description,
            boolean active,
            int totalDoctors) {

        this.id = id;
        this.departmentName = departmentName;
        this.description = description;
        this.active = active;
        this.totalDoctors = totalDoctors;
    }

    public Long getId() {
        return id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public int getTotalDoctors() {
        return totalDoctors;
    }
}