
package com.kvs.main.admin.service;

import com.kvs.main.user.dto.CreateUserRequest;
import com.kvs.main.user.dto.UserResponse;

public interface AdminService {

    // Create User Account
    UserResponse createUser(CreateUserRequest request);

    // Link Patient Profile with User Account
    void linkPatientToUser(Long patientId, Long userId);

    // Reset User Password
    void resetUserPassword(Long userId, String newPassword);

    // Link Doctor Profile with User Account
    void linkDoctorToUser(Long doctorId, Long userId);
}
