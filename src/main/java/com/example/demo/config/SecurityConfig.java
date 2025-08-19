package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .authorizeHttpRequests(auth -> auth.requestMatchers("/login").permitAll()
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        // .loginPage("/login") //cuando esté el form del front creado descomentar esto
                        .defaultSuccessUrl("/v1/session")
                        .successHandler((request, response, authentication) -> {
                            response.sendRedirect("/v1/session");
                        })
                        .permitAll())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.ALWAYS)
                        // .invalidSessionUrl("/login")
                        .maximumSessions(1)
                        .sessionRegistry(sessionRegistry()))
                // .formLogin()
                // .successHandler(succesHandler())
                // .permitAll()
                // .and()
                // .sessionManagement()
                // .sessionCreationPolicy(SessionCreationPolicy.ALWAYS)
                // .invalidSessionUrl("/login")
                // .maximumSessions(1)
                // .expiredUrl("/login")
                // .sessionRegistry(sessionRegistry())
                // .and()
                // .sessionFixation()
                // .migrateSession()
                // .and()
                // .httpBasic()
                // .and()
                .build();

    }

    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

    public AuthenticationSuccessHandler succesHandler() {
        return (request, response, authentication) -> {
            response.sendRedirect("/v1/session");
        };

    }
}
