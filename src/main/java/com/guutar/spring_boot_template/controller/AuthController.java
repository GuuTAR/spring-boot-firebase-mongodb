package com.guutar.spring_boot_template.controller;

import org.springframework.context.annotation.Conditional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.google.firebase.auth.FirebaseToken;
import com.guutar.spring_boot_template.config.FirebaseConfig;
import com.guutar.spring_boot_template.dto.LoginRequest;
import com.guutar.spring_boot_template.dto.LoginResponse;
import com.guutar.spring_boot_template.dto.UserDetailsResponse;
import com.guutar.spring_boot_template.service.AuthService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@Conditional(FirebaseConfig.CredentialsConfigured.class)
public class AuthController {

    private static final String BEARER_PREFIX = "Bearer ";

    private final AuthService firebaseAuthService;

    public AuthController(AuthService firebaseAuthService) {
        this.firebaseAuthService = firebaseAuthService;
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "bearerAuth")
    public UserDetailsResponse me(@Parameter(hidden = true) @RequestHeader("Authorization") String authorization) {
        FirebaseToken token = firebaseAuthService.verifyIdToken(extractBearerToken(authorization));
        return new UserDetailsResponse(
            token.getUid(),
            token.getEmail(),
            token.isEmailVerified(),
            token.getName(),
            token.getPicture());
    }

    @PostMapping("/token")
    public LoginResponse token(@Valid @RequestBody LoginRequest request) {
        return firebaseAuthService.signInWithEmailAndPassword(request.email(), request.password());
    }

    private String extractBearerToken(String authorization) {
        if (!authorization.startsWith(BEARER_PREFIX)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing or malformed Authorization header");
        }
        return authorization.substring(BEARER_PREFIX.length());
    }
}
