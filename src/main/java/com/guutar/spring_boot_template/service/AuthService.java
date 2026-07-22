package com.guutar.spring_boot_template.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Conditional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import com.guutar.spring_boot_template.config.FirebaseConfig;
import com.guutar.spring_boot_template.dto.LoginResponse;

@Service
@Conditional(FirebaseConfig.CredentialsConfigured.class)
public class AuthService {

    private final FirebaseApp firebaseApp;
    private final String webApiKey;
    private final RestClient restClient;

    public AuthService(FirebaseApp firebaseApp, @Value("${firebase.web-api-key}") String webApiKey) {
        this.firebaseApp = firebaseApp;
        this.webApiKey = webApiKey;
        this.restClient = RestClient.create("https://identitytoolkit.googleapis.com/v1");
    }

    public FirebaseToken verifyIdToken(String idToken) {
        try {
            return FirebaseAuth.getInstance(firebaseApp).verifyIdToken(idToken);
        } catch (FirebaseAuthException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid or expired token", e);
        }
    }

    public LoginResponse signInWithEmailAndPassword(String email, String password) {
        SignInResponse response;
        try {
            response = restClient.post()
                .uri("/accounts:signInWithPassword?key={key}", webApiKey)
                .body(new SignInRequest(email, password, true))
                .retrieve()
                .body(SignInResponse.class);
        } catch (HttpClientErrorException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password", e);
        }

        return new LoginResponse(response.idToken(), Integer.parseInt(response.expiresIn()));
    }

    private record SignInRequest(String email, String password, boolean returnSecureToken) {
    }

    private record SignInResponse(String idToken, String expiresIn) {
    }
}
