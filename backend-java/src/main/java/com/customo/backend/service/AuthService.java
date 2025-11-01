package com.customo.backend.service;

import com.customo.backend.dto.*;
import com.customo.backend.entity.RefreshToken;
import com.customo.backend.entity.User;
import com.customo.backend.repository.RefreshTokenRepository;
import com.customo.backend.repository.UserRepository;
import com.customo.backend.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, RefreshTokenRepository refreshTokenRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        Optional<User> existing = userRepository.findByEmail(req.email);
        if (existing.isPresent()) throw new IllegalArgumentException("User already exists");

        User u = new User();
        u.setId(UUID.randomUUID().toString());
        u.setEmail(req.email);
        u.setPassword(passwordEncoder.encode(req.password));
        u.setFirstName(req.firstName);
        u.setLastName(req.lastName);
        u.setPhone(req.phone);
        u.setCompany(req.company);
        userRepository.save(u);

        // Generate refresh token
        String refreshTokenValue = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plusSeconds(30 * 24 * 60 * 60); // 30 days
        RefreshToken refreshToken = new RefreshToken(u, refreshTokenValue, expiresAt);
        refreshTokenRepository.save(refreshToken);

        AuthResponse resp = new AuthResponse();
        resp.token = jwtUtil.generateAccessToken(u.getId(), u.getEmail());
        resp.refreshToken = refreshTokenValue;
        AuthResponse.UserDTO userDTO = new AuthResponse.UserDTO();
        userDTO.id = u.getId(); userDTO.email = u.getEmail(); userDTO.firstName = u.getFirstName();
        userDTO.lastName = u.getLastName(); userDTO.phone = u.getPhone(); userDTO.company = u.getCompany();
        userDTO.role = u.getRole();
        resp.user = userDTO;
        return resp;
    }

    @Transactional
    public AuthResponse login(AuthRequest req) {
        User u = userRepository.findByEmail(req.email).orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!u.isActive()) throw new IllegalArgumentException("Invalid credentials");
        if (!passwordEncoder.matches(req.password, u.getPassword())) throw new IllegalArgumentException("Invalid credentials");

        // Revoke existing refresh tokens for this user
        refreshTokenRepository.deleteByUserAndRevokedFalse(u);

        // Generate new refresh token
        String refreshTokenValue = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plusSeconds(30 * 24 * 60 * 60); // 30 days
        RefreshToken refreshToken = new RefreshToken(u, refreshTokenValue, expiresAt);
        refreshTokenRepository.save(refreshToken);

        AuthResponse resp = new AuthResponse();
        resp.token = jwtUtil.generateAccessToken(u.getId(), u.getEmail());
        resp.refreshToken = refreshTokenValue;
        AuthResponse.UserDTO userDTO = new AuthResponse.UserDTO();
        userDTO.id = u.getId(); userDTO.email = u.getEmail(); userDTO.firstName = u.getFirstName();
        userDTO.lastName = u.getLastName(); userDTO.phone = u.getPhone(); userDTO.company = u.getCompany();
        userDTO.role = u.getRole();
        resp.user = userDTO;
        return resp;
    }

    public User findById(String id) {
        return userRepository.findById(id).orElse(null);
    }

    public User updateProfile(String id, ProfileUpdateRequest req) {
        User u = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
        u.setFirstName(req.firstName);
        u.setLastName(req.lastName);
        u.setPhone(req.phone);
        u.setCompany(req.company);
        return userRepository.save(u);
    }

    public void changePassword(String id, ChangePasswordRequest req) {
        User u = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
        if (!passwordEncoder.matches(req.currentPassword, u.getPassword())) throw new IllegalArgumentException("Current password is incorrect");
        u.setPassword(passwordEncoder.encode(req.newPassword));
        userRepository.save(u);
    }

    @Transactional
    public AuthResponse refreshToken(String refreshTokenValue) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        if (refreshToken.isRevoked() || refreshToken.getExpiresAt().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Refresh token expired or revoked");
        }

        User user = refreshToken.getUser();

        // Generate new access token
        String newAccessToken = jwtUtil.generateAccessToken(user.getId(), user.getEmail());

        // Optionally rotate refresh token (generate new one and revoke old)
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);

        String newRefreshTokenValue = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plusSeconds(30 * 24 * 60 * 60); // 30 days
        RefreshToken newRefreshToken = new RefreshToken(user, newRefreshTokenValue, expiresAt);
        refreshTokenRepository.save(newRefreshToken);

        AuthResponse resp = new AuthResponse();
        resp.token = newAccessToken;
        resp.refreshToken = newRefreshTokenValue;
        AuthResponse.UserDTO userDTO = new AuthResponse.UserDTO();
        userDTO.id = user.getId(); userDTO.email = user.getEmail(); userDTO.firstName = user.getFirstName();
        userDTO.lastName = user.getLastName(); userDTO.phone = user.getPhone(); userDTO.company = user.getCompany();
        userDTO.role = user.getRole();
        resp.user = userDTO;
        return resp;
    }

    @Transactional
    public void logoutAllSessions(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        refreshTokenRepository.deleteByUserAndRevokedFalse(user);
    }
}
