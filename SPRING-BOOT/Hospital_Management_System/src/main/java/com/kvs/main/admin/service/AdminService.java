
package com.kvs.main.admin.service;

import java.util.List;

import com.kvs.main.user.dto.CreateUserRequest;
import com.kvs.main.user.dto.UserResponse;

public interface AdminService {

    // Create user
    UserResponse createUser(CreateUserRequest request);

    // Get all users
    List<UserResponse> getAllUsers();

    // Link patient profile
    void linkPatientToUser(Long patientId, Long userId);

    // Reset user password
    void resetUserPassword(Long userId, String newPassword);

    // Link doctor profile
    void linkDoctorToUser(Long doctorId, Long userId);

    // Disable user account
    void disableUser(Long userId);

    // Enable user account
    void enableUser(Long userId);
}
