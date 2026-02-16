package com.mycodewave.iprato.service;

import com.mycodewave.iprato.io.UserRequest;
import com.mycodewave.iprato.io.UserResponse;

public interface UserService {

    UserResponse registerUser(UserRequest request);

    String findByUserId();
}
