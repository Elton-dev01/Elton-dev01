package dev.elton.netops;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class SecurityConfig {
    @Bean
    UserDetailsService users(@Value("${netops.operator-password}") String op,
                             @Value("${netops.viewer-password}") String viewer) {
        if (op.length() < 12 || viewer.length() < 12 || op.equals(viewer)) {
            throw new IllegalArgumentException("Set two distinct passwords of at least 12 characters");
        }
        var encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        return new InMemoryUserDetailsManager(
            User.withUsername("operator").password(encoder.encode(op)).roles("OPERATOR").build(),
            User.withUsername("viewer").password(encoder.encode(viewer)).roles("VIEWER").build());
    }

    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/health", "/error", "/login.html", "/login.js", "/style.css", "/api/csrf").permitAll()
                .requestMatchers("/actuator/**").hasRole("OPERATOR")
                .requestMatchers(HttpMethod.POST, "/api/incidents/**").hasRole("OPERATOR")
                .requestMatchers(HttpMethod.PATCH, "/api/incidents/**").hasRole("OPERATOR")
                .anyRequest().authenticated())
            .formLogin(form -> form.loginPage("/login.html").loginProcessingUrl("/login").failureUrl("/login.html?error").defaultSuccessUrl("/", true).permitAll())
            .logout(logout -> logout.logoutSuccessUrl("/login.html?logout"))
            .headers(headers -> headers.contentSecurityPolicy(policy -> policy.policyDirectives(
                "default-src 'self'; object-src 'none'; base-uri 'self'; frame-ancestors 'none'; form-action 'self'")))
            .build();
    }
}
