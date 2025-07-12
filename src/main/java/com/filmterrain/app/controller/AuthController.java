package com.filmterrain.app.controller;

import com.filmterrain.app.model.User;
import com.filmterrain.app.dto.LoginRequest;
import com.filmterrain.app.dto.UserDto;
import com.filmterrain.app.dto.UserResponseDto;
import com.filmterrain.app.service.AuthenticationService;
import com.filmterrain.app.service.JwtService;
import com.filmterrain.app.service.UserService;
import com.filmterrain.app.util.ErrorResponseUtil;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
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

    public AuthController(JwtService jwtService, AuthenticationService authenticationService, UserService userService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticate(@RequestBody LoginRequest loginUserDto) {
        try {
            User authenticatedUser = authenticationService.authenticate(loginUserDto);

            String jwtToken = jwtService.generateToken(authenticatedUser);

            UserResponseDto loginResponse = userService.toResponseDto(authenticatedUser);

            loginResponse.setToken(jwtToken);
            loginResponse.setExpiresIn(jwtService.getExpirationTime());

            return ResponseEntity.ok(loginResponse);

        } catch (BadCredentialsException | UsernameNotFoundException e) {
            return ErrorResponseUtil.handleAuthenticationException(e);

        } catch (Exception e) {
            return ErrorResponseUtil.handleGenericException(e, "login");
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody UserDto userDto) {
        try {
            User registeredUser = authenticationService.signup(userDto);
            return ResponseEntity.ok(registeredUser);

        } catch (Exception e) {
            return ErrorResponseUtil.handleGenericException(e, "user registration");
        }
    }
}