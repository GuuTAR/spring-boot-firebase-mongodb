package com.guutar.spring_boot_template.config;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.type.AnnotatedTypeMetadata;
import org.springframework.util.StringUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

@Configuration
@Conditional(FirebaseConfig.CredentialsConfigured.class)
public class FirebaseConfig {

    @Bean
    public FirebaseApp firebaseApp(
            @Value("${firebase.project-id}") String projectId,
            @Value("${firebase.private-key-id}") String privateKeyId,
            @Value("${firebase.private-key}") String privateKey,
            @Value("${firebase.client-email}") String clientEmail,
            @Value("${firebase.client-id}") String clientId) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        ObjectNode credentialsNode = mapper.createObjectNode();
        credentialsNode.put("type", "service_account");
        credentialsNode.put("project_id", projectId);
        credentialsNode.put("private_key_id", privateKeyId);
        credentialsNode.put("private_key", privateKey.replace("\\n", "\n"));
        credentialsNode.put("client_email", clientEmail);
        credentialsNode.put("client_id", clientId);
        credentialsNode.put("token_uri", "https://oauth2.googleapis.com/token");

        GoogleCredentials credentials = GoogleCredentials.fromStream(
            new ByteArrayInputStream(mapper.writeValueAsBytes(credentialsNode)));

        FirebaseOptions options = FirebaseOptions.builder()
            .setCredentials(credentials)
            .setProjectId(projectId)
            .build();

        return FirebaseApp.getApps().isEmpty()
            ? FirebaseApp.initializeApp(options)
            : FirebaseApp.getInstance();
    }

    public static class CredentialsConfigured implements Condition {
        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            return StringUtils.hasText(context.getEnvironment().getProperty("firebase.project-id"))
                && StringUtils.hasText(context.getEnvironment().getProperty("firebase.private-key"))
                && StringUtils.hasText(context.getEnvironment().getProperty("firebase.client-email"))
                && StringUtils.hasText(context.getEnvironment().getProperty("firebase.client-id"));
        }
    }
}
