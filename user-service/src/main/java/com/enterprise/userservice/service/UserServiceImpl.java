package com.enterprise.userservice.service;

import com.enterprise.userservice.Dto.UsersDto;
import com.enterprise.userservice.Dto.UsersResponseDto;
import com.enterprise.userservice.Dto.ViewDto;
import com.enterprise.userservice.Repo.UsersRepo;
import com.enterprise.userservice.entity.Users;
import com.enterprise.userservice.exception.EmailAlreadyExistsException;
import com.enterprise.userservice.exception.InvalidCredentialsException;
import com.enterprise.userservice.exception.UserNotFoundException;
import com.enterprise.userservice.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    public static final String CUSTOMER = "CUSTOMER";

    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UsersRepo usersRepo;
    private final JwtUtil jwtUtil;


    @Override
    public UsersResponseDto register(UsersDto usersDto) {
        String email = usersDto.getEmail();
        Users existingUser = usersRepo.findByEmail(email);
        if (existingUser == null) {
            String encode = passwordEncoder.encode(usersDto.getPassword());
            Users user = new Users(usersDto.getName(), usersDto.getEmail(), encode, CUSTOMER, LocalDateTime.now());
            usersRepo.save(user);
            return modelMapper.map(user, UsersResponseDto.class);
        } else {
            throw new EmailAlreadyExistsException("Email already registered");
        }

    }

    @Override
    public UsersResponseDto login(UsersDto usersDto) {
        Users existingUser = usersRepo.findByEmail(usersDto.getEmail());
        if (existingUser == null) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        boolean matches = passwordEncoder.matches(usersDto.getPassword(), existingUser.getPassword());
        if (matches) {
            UsersResponseDto usersResponseDto = modelMapper.map(existingUser, UsersResponseDto.class);
            String generateToken = jwtUtil.generateToken(existingUser);
            usersResponseDto.setToken(generateToken);
            return usersResponseDto;
        } else {
            throw new InvalidCredentialsException("Invalid email or password");
        }
    }

    @Override
    public ViewDto getUserprofile(Long userid) {
        Users user = usersRepo.findById(userid).orElseThrow(() ->
                new UserNotFoundException("user with this id not found"));
        return modelMapper.map(user, ViewDto.class);
    }
}
