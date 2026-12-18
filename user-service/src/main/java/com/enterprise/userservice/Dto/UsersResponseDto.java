package com.enterprise.userservice.Dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@RequiredArgsConstructor
public class UsersResponseDto {
    private String name;
    private String email;
    private String role;
    private LocalDateTime created_at;
    private String token;
}
