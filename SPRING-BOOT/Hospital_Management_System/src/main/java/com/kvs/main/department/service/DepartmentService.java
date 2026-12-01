package com.kvs.main.department.service;

import java.util.List;

import com.kvs.main.department.dto.DepartmentRequest;
import com.kvs.main.department.dto.DepartmentResponse;

public interface DepartmentService {

    // Create Department
    DepartmentResponse addDepartment(DepartmentRequest request);

    // Get All Departments
    List<DepartmentResponse> getAllDepartments();

    // Get Department By ID
    DepartmentResponse getDepartmentById(Long id);

    // Update Department
    DepartmentResponse updateDepartment(
            Long id, DepartmentRequest request);

    // Delete Department
    void deleteDepartment(Long id);
}
