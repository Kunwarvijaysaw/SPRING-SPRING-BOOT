
package com.kvs.main.user.service;

import com.kvs.main.user.dto.CreateUserRequest;
import com.kvs.main.user.dto.UserResponse;

public interface AdminService {

    UserResponse createUser(CreateUserRequest request);

    void disableUser(Long userId);

    void enableUser(Long userId);
}
