package com.ecobin.service;

import com.ecobin.dto.AuthResponse;
import com.ecobin.dto.LoginRequest;
import com.ecobin.dto.RegisterRequest;
import com.ecobin.entity.User;
import com.ecobin.repository.UserRepository;
import com.ecobin.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Service for handling authentication operations.
 */
@Service
@Transactional
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Value("${jwt.expiration}")
    private int jwtExpirationMs;

    /**
     * Authenticate user with login credentials.
     */
    public AuthResponse authenticateUser(LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmail(),
                    loginRequest.getPassword()
                )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            User userDetails = (User) authentication.getPrincipal();

            // Update last login
            userRepository.updateLastLogin(userDetails.getId(), LocalDateTime.now());

            String jwt = jwtUtils.generateToken(userDetails);
            String refreshToken = jwtUtils.generateRefreshToken(userDetails.getEmail());

            return AuthResponse.success(jwt, new com.ecobin.dto.UserDto(userDetails), (long) jwtExpirationMs);
        } catch (AuthenticationException e) {
            throw new RuntimeException("Invalid email or password", e);
        }
    }

    /**
     * Register a new user.
     */
    public AuthResponse registerUser(RegisterRequest registerRequest) {
        // Validate terms agreement
        if (!registerRequest.isAgreeToTerms()) {
            throw new IllegalArgumentException("You must agree to the terms and conditions");
        }

        // Check if user already exists
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new IllegalArgumentException("Email is already registered");
        }

        // Create new user
        User user = new User();
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setEmail(registerRequest.getEmail());
        user.setPasswordHash(passwordEncoder.encode(registerRequest.getPassword()));
        user.setPhoneNumber(registerRequest.getPhoneNumber());
        user.setAddress(registerRequest.getAddress());
        user.setCity(registerRequest.getCity());
        user.setState(registerRequest.getState());
        user.setPostalCode(registerRequest.getPostalCode());
        user.setRole(User.Role.USER);
        user.setIsEmailVerified(false); // Will be verified via email
        user.setIsActive(true);

        // Save user
        User savedUser = userRepository.save(user);

        // TODO: Send verification email

        String jwt = jwtUtils.generateToken(savedUser);
        String refreshToken = jwtUtils.generateRefreshToken(savedUser.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "User registered successfully. Please check your email for verification.");

        AuthResponse authResponse = AuthResponse.success(jwt, new com.ecobin.dto.UserDto(savedUser), (long) jwtExpirationMs);
        authResponse.setRefreshToken(refreshToken);
        authResponse.setMessage("Registration successful");

        return authResponse;
    }

    /**
     * Refresh JWT token.
     */
    public AuthResponse refreshToken(String refreshToken) {
        try {
            String username = jwtUtils.extractUsername(refreshToken);
            User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

            if (!user.getIsActive()) {
                throw new RuntimeException("User account is disabled");
            }

            String newToken = jwtUtils.refreshToken(refreshToken);
            String newRefreshToken = jwtUtils.generateRefreshToken(username);

            AuthResponse response = AuthResponse.success(newToken, new com.ecobin.dto.UserDto(user), (long) jwtExpirationMs);
            response.setRefreshToken(newRefreshToken);

            return response;
        } catch (Exception e) {
            throw new RuntimeException("Failed to refresh token", e);
        }
    }

    /**
     * Logout user (in a stateless JWT setup, this mainly handles client-side token invalidation).
     */
    public void logout() {
        SecurityContextHolder.clearContext();
        // In a real implementation, you might add the token to a blacklist
        // or use Redis to store invalid tokens
    }

    /**
     * Validate token and get user information.
     */
    public com.ecobin.dto.UserDto validateTokenAndGetUser(String token) {
        if (!jwtUtils.validateTokenFormat(token)) {
            throw new IllegalArgumentException("Invalid token format");
        }

        String email = jwtUtils.extractUsername(token);
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getIsActive()) {
            throw new RuntimeException("User account is disabled");
        }

        return new com.ecobin.dto.UserDto(user);
    }

    /**
     * Change user password.
     */
    public void changePassword(String email, String currentPassword, String newPassword) {
        // Authenticate with current password
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, currentPassword)
            );
        } catch (AuthenticationException e) {
            throw new RuntimeException("Current password is incorrect");
        }

        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    /**
     * Request password reset (would send email in real implementation).
     */
    public void requestPasswordReset(String email) {
        User user = userRepository.findByEmail(email)
            .orElse(null);

        if (user != null && user.getIsActive()) {
            // TODO: Generate reset token and send email
            // For now, just acknowledge the request exists
        }
        // Always return success to prevent email enumeration attacks
    }

    /**
     * Reset password with reset token.
     */
    public void resetPassword(String resetToken, String newPassword) {
        // TODO: Validate reset token and implement password reset
        // For now, this is a placeholder
        throw new UnsupportedOperationException("Password reset not yet implemented");
    }
}