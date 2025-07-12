package com.filmterrain.app.service;

import com.filmterrain.app.dto.LoginRequest;
import com.filmterrain.app.dto.UserDto;
import com.filmterrain.app.model.User;
import com.filmterrain.app.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;

    }

    public User authenticate(LoginRequest loginRequest) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()));
        } catch (BadCredentialsException e) {
            System.err.println("Authentication failed for user: " + loginRequest.getEmail() + " - Invalid credentials");
            throw new BadCredentialsException("Invalid email or password");
        } catch (AuthenticationException e) {
            System.err.println("Authentication failed for user: " + loginRequest.getEmail() + " - " + e.getMessage());
            throw new BadCredentialsException("Authentication failed: " + e.getMessage());
        }

        return userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(
                        () -> new UsernameNotFoundException("User not found with email: " + loginRequest.getEmail()));
    }

    public User signup(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setEmail(userDto.getEmail());
        // hash user password
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        return userRepository.save(user);
    }
}