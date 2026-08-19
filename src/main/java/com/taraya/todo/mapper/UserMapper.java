package com.taraya.todo.mapper;

import com.taraya.todo.dto.SignUpRequest;
import com.taraya.todo.dto.SignUpResponse;
import com.taraya.todo.model.User;

public class UserMapper {

    public static User toUser(SignUpRequest signUpRequest) {
        return User.builder()
                .name(signUpRequest.getName())
                .email(signUpRequest.getEmail())
                .password(signUpRequest.getPassword())
                .build();
    }

    public static SignUpResponse toSignUpResponse(User user) {
        return SignUpResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
}
