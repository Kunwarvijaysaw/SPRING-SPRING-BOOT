
package com.kvs.main.admin.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kvs.main.admin.service.AdminService;
import com.kvs.main.user.dto.CreateUserRequest;
import com.kvs.main.user.dto.UserResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // CREATE USER ACCOUNT
    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        UserResponse response = adminService.createUser(request);

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }

    // LINK PATIENT PROFILE WITH PATIENT LOGIN ACCOUNT
    @PutMapping("/patients/{patientId}/link-user/{userId}")
    public ResponseEntity<String> linkPatientToUser(
            @PathVariable Long patientId,
            @PathVariable Long userId) {

        adminService.linkPatientToUser(patientId, userId);

        return ResponseEntity.ok(
                "Patient profile linked successfully");
    }

    // RESET DOCTOR PASSWORD
    @PutMapping("/users/{userId}/reset-password")
    public ResponseEntity<String> resetUserPassword(
            @PathVariable Long userId,
            @RequestBody ResetPasswordRequest request) {

        adminService.resetUserPassword(
                userId, request.getPassword());

        return ResponseEntity.ok(
                "Doctor password reset successfully");
    }

    // Request DTO
    public static class ResetPasswordRequest {

        private String password;

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
    

    // LINK DOCTOR PROFILE WITH DOCTOR LOGIN ACCOUNT
    @PutMapping("/doctors/{doctorId}/link-user/{userId}")
    public ResponseEntity<String> linkDoctorToUser(
            @PathVariable Long doctorId,
            @PathVariable Long userId) {

        adminService.linkDoctorToUser(doctorId, userId);

        return ResponseEntity.ok(
                "Doctor profile linked successfully");
    }

}
