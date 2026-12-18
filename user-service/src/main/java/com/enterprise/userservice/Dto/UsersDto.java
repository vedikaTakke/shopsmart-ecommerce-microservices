package com.enterprise.userservice.Dto;

import jakarta.persistence.Column;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@RequiredArgsConstructor
public class UsersDto {
    private String name;
    private String email;
    private String password;

}
