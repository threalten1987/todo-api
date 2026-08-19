package com.taraya.todo.service;

import com.taraya.todo.dto.AuthRequest;
import com.taraya.todo.dto.AuthResponse;
import com.taraya.todo.dto.SignUpRequest;
import com.taraya.todo.dto.SignUpResponse;

public interface UserService {

    AuthResponse signIn(AuthRequest request);

    SignUpResponse signUp(SignUpRequest request);

    SignUpResponse updateProfile(Long id, SignUpRequest request);

    void deleteUser(Long id);

    SignUpResponse getUserById(Long id);

}
