package com.kntstudent.university.service;

import com.kntstudent.university.dto.KntStudentAuthDtos.JwtResponse;
import com.kntstudent.university.dto.KntStudentAuthDtos.LoginRequest;
import com.kntstudent.university.dto.KntStudentAuthDtos.RegisterRequest;
import com.kntstudent.university.entity.KntStudentRole;
import com.kntstudent.university.entity.KntStudentUser;
import com.kntstudent.university.exception.KntStudentBadRequestException;
import com.kntstudent.university.repository.KntStudentUserRepository;
import com.kntstudent.university.security.KntStudentJwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KntStudentAuthService {

    private final KntStudentUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final KntStudentJwtService jwtService;
    private final KntStudentAsyncService asyncService;

    @Transactional
    public JwtResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new KntStudentBadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new KntStudentBadRequestException("Email already exists");
        }

        KntStudentUser user = KntStudentUser.builder()
                .fullName(request.fullName())
                .username(request.username())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role() == null ? KntStudentRole.STUDENT : request.role())
                .enabled(true)
                .build();
        KntStudentUser saved = userRepository.save(user);
        asyncService.sendWelcomeMessage(saved);
        return toJwtResponse(saved);
    }

    @Transactional(readOnly = true)
    public JwtResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.usernameOrEmail(),
                request.password()
        ));
        KntStudentUser user = userRepository.findByUsernameOrEmail(request.usernameOrEmail(), request.usernameOrEmail())
                .orElseThrow(() -> new KntStudentBadRequestException("User not found"));
        return toJwtResponse(user);
    }

    private JwtResponse toJwtResponse(KntStudentUser user) {
        return new JwtResponse(
                jwtService.generateToken(user),
                "Bearer",
                jwtService.getExpirationSeconds(),
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
        );
    }
}
