package de.dmitrij.patuk.mytinydms.web;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer((oauth2) -> oauth2.jwt(
                        Customizer.withDefaults()));
        return http.build();
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        var decoder = NimbusJwtDecoder
                .withJwkSetUri("https://localhost:8443/realms/my-enterprise-realm/protocol/openid-connect/certs")
                .build();

        decoder.setJwtValidator(tokenValidator());
        return decoder;
    }


    public OAuth2TokenValidator<Jwt> tokenValidator() {
        var issuerValidator = new JwtIssuerValidator(
                "https://10.0.2.2:8443/realms/my-enterprise-realm");
        final List<OAuth2TokenValidator<Jwt>> validators =
                List.of(new JwtTimestampValidator(),
                        issuerValidator);
        return new DelegatingOAuth2TokenValidator<>(validators);
    }


    @Value("${app.ssl.trust-store}")
    private String trustStore;

    @Value("${app.ssl.trust-store-password}")
    private String trustStorePassword;

    @PostConstruct
    public void init() {
        System.setProperty("javax.net.ssl.trustStore", trustStore);
        System.setProperty("javax.net.ssl.trustStorePassword", trustStorePassword);
    }
}
