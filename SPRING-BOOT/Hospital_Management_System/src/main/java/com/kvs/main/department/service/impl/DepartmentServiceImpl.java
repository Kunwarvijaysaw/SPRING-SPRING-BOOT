package com.kvs.main.department.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kvs.main.common.exception.ResourceNotFoundException;
import com.kvs.main.department.dto.DepartmentRequest;
import com.kvs.main.department.dto.DepartmentResponse;
import com.kvs.main.department.entity.Department;
import com.kvs.main.department.repository.DepartmentRepository;
import com.kvs.main.department.service.DepartmentService;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(
            DepartmentRepository departmentRepository) {

        this.departmentRepository = departmentRepository;
    }

    // Convert Entity into Response DTO
    private DepartmentResponse mapToResponse(
            Department department) {

        return new DepartmentResponse(
                department.getId(),
                department.getDepartmentName(),
                department.getDescription(),
                department.isActive(),
                department.getDoctors().size()
        );
    }

    // Create Department
    @Override
    public DepartmentResponse addDepartment(
            DepartmentRequest request) {

        if (departmentRepository.existsByDepartmentName(
                request.getDepartmentName())) {

            throw new IllegalArgumentException(
                    "Department name already exists");
        }

        Department department = new Department();

        department.setDepartmentName(request.getDepartmentName());
        department.setDescription(request.getDescription());
        department.setActive(request.isActive());

        Department savedDepartment =
                departmentRepository.save(department);

        return mapToResponse(savedDepartment);
    }

    // Get All Departments
    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> getAllDepartments() {

        return departmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Department By ID
    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Department not found with ID: " + id));

        return mapToResponse(department);
    }

    // Update Department
    @Override
    public DepartmentResponse updateDepartment(
            Long id, DepartmentRequest request) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Department not found with ID: " + id));

        if (departmentRepository.existsByDepartmentNameAndIdNot(
                request.getDepartmentName(), id)) {

            throw new IllegalArgumentException(
                    "Department name already exists");
        }

        department.setDepartmentName(request.getDepartmentName());
        department.setDescription(request.getDescription());
        department.setActive(request.isActive());

        Department updatedDepartment =
                departmentRepository.save(department);

        return mapToResponse(updatedDepartment);
    }

    // Delete Department
    @Override
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Department not found with ID: " + id));

        // Check whether doctors are assigned
        if (!department.getDoctors().isEmpty()) {

            throw new IllegalArgumentException(
                    "Cannot delete department because doctors "
                    + "are assigned to this department");
        }

        departmentRepository.delete(department);
    }
}
