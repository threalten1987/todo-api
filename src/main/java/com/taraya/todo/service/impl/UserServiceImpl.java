package com.taraya.todo.service.impl;

import com.taraya.todo.dto.AuthRequest;
import com.taraya.todo.dto.AuthResponse;
import com.taraya.todo.dto.SignUpRequest;
import com.taraya.todo.dto.SignUpResponse;
import com.taraya.todo.service.UserService;
import com.taraya.todo.model.User;
import com.taraya.todo.repository.UserRespository;
import com.taraya.todo.security.JwtUtils;
import com.taraya.todo.mapper.UserMapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRespository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public UserServiceImpl(UserRespository userRepository, PasswordEncoder passwordEncoder,
            JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @Override
    public AuthResponse signIn(AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return AuthResponse.builder()
                .token(jwtUtils.generateToken(user.getEmail()))
                .build();
    }

    @Override
    public SignUpResponse signUp(SignUpRequest request) {
        User user = UserMapper.toUser(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        return UserMapper.toSignUpResponse(savedUser);
    }

    @Override
    public SignUpResponse updateProfile(Long id, SignUpRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        User savedUser = userRepository.save(user);
        return UserMapper.toSignUpResponse(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

    @Override
    public SignUpResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.toSignUpResponse(user);
    }

}
