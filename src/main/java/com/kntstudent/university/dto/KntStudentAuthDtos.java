package com.kntstudent.university.dto;

import com.kntstudent.university.entity.KntStudentRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class KntStudentAuthDtos {

    private KntStudentAuthDtos() {
    }

    public record RegisterRequest(
            @NotBlank @Size(min = 3, max = 120) String fullName,
            @NotBlank @Size(min = 3, max = 80) String username,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 8, max = 80) String password,
            KntStudentRole role
    ) {
    }

    public record LoginRequest(
            @NotBlank String usernameOrEmail,
            @NotBlank String password
    ) {
    }

    public record JwtResponse(
            String accessToken,
            String tokenType,
            long expiresInSeconds,
            Long userId,
            String username,
            String email,
            KntStudentRole role
    ) {
    }
}
