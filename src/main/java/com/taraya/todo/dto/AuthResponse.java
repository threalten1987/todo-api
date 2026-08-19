package com.taraya.todo.dto;

import lombok.Builder;

@Builder
public record AuthResponse(String token) {

}
