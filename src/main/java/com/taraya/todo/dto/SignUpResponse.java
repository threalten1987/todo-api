package com.taraya.todo.dto;

import lombok.Builder;

@Builder
public record SignUpResponse(
        Long id,
        String name,
        String email) {

}
