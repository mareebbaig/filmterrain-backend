package com.filmterrain.app.controller;

import com.filmterrain.app.model.User;
import com.filmterrain.app.dto.LoginRequest;
import com.filmterrain.app.dto.UserDto;
import com.filmterrain.app.dto.UserResponseDto;
import com.filmterrain.app.service.AuthenticationService;
import com.filmterrain.app.service.JwtService;
import com.filmterrain.app.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/auth")
@RestController
public class AuthController {
    private final JwtService jwtService;

    private final AuthenticationService authenticationService;

    private final UserService userService;

    public AuthController(JwtService jwtService, AuthenticationService authenticationService,UserService userService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.userService = userService; 
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> authenticate(@RequestBody LoginRequest loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);
        

        UserResponseDto loginResponse = userService.toResponseDto(authenticatedUser);

        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody UserDto userDto) {
        User registeredUser = authenticationService.signup(userDto);

        return ResponseEntity.ok(registeredUser);
    }
}