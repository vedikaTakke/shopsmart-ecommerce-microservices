package com.enterprise.userservice.service;

import com.enterprise.userservice.Dto.UsersDto;
import com.enterprise.userservice.Dto.UsersResponseDto;
import com.enterprise.userservice.Dto.ViewDto;

public interface UserService {
    UsersResponseDto register(UsersDto usersDto);

    UsersResponseDto login(UsersDto usersDto);

    ViewDto getUserprofile(Long userid);
}
