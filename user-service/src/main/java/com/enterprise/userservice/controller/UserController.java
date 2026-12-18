package com.enterprise.userservice.controller;

import com.enterprise.userservice.Dto.UsersDto;
import com.enterprise.userservice.Dto.UsersResponseDto;
import com.enterprise.userservice.Dto.ViewDto;
import com.enterprise.userservice.Model.ApiResponse;
import com.enterprise.userservice.service.UserService;
import com.enterprise.userservice.util.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.jar.JarFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UsersResponseDto>> register(@Valid @RequestBody UsersDto usersDto) {
        UsersResponseDto user = userService.register(usersDto);
        ApiResponse<UsersResponseDto> response = new ApiResponse<>(HttpStatus.CREATED.value(), "Successful register", user);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UsersResponseDto>> login(@Valid @RequestBody UsersDto usersDto) {
        UsersResponseDto user = userService.login(usersDto);
        ApiResponse<UsersResponseDto> response = new ApiResponse<>(HttpStatus.OK.value(), "Successful Login", user);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<ViewDto>> getUserProfile(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (authHeader == null & !authHeader.startsWith("Bearer ")) {
            ApiResponse<ViewDto> response = new ApiResponse<>(HttpStatus.UNAUTHORIZED.value(), "Missing or invalid token", null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        String token = authHeader.substring(7);
        if (!jwtUtil.validateToken(token)) {
            ApiResponse<ViewDto> response = new ApiResponse<>(HttpStatus.UNAUTHORIZED.value(), "Invalid or expired token", null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        Long userid = jwtUtil.extractUserId(token);
        ViewDto profileDetails = userService.getUserprofile(userid);
        ApiResponse<ViewDto> response =new ApiResponse<>(HttpStatus.OK.value(), "successful retrive user profile" ,profileDetails);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
