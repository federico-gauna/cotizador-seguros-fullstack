package com.seguros.cotizador.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.seguros.cotizador.security.AccessDeniedHandlerJwt;
import com.seguros.cotizador.security.JwtAuthenticationFilter;

import jakarta.servlet.DispatcherType;

@Configuration 
@EnableMethodSecurity 
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final AuthenticationEntryPoint authenticationEntryPoint;
    private final AccessDeniedHandlerJwt accessDeniendHandlerJwt;
    
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
            AuthenticationEntryPoint authenticationEntryPoint, AccessDeniedHandlerJwt accessDeniendHandlerJwt) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.authenticationEntryPoint = authenticationEntryPoint;
        this.accessDeniendHandlerJwt = accessDeniendHandlerJwt;
    }

    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session
                    .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint(authenticationEntryPoint)
                .accessDeniedHandler(accessDeniendHandlerJwt)
            )
            .authorizeHttpRequests(auth -> auth
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                .requestMatchers(HttpMethod.POST,
                    "/api/auth/login",
                    "/api/auth/register"
                ).permitAll()
                .requestMatchers(HttpMethod.GET,
                    "/",
                    "/index.html",
                    "/estilos.css",
                    "/planes.js",
                    "/login.html",
                    "/registro.html",
                    "/auth.css",
                    "/auth.js",
                    "/api/plan"
                ).permitAll()
                //GET permitido para admin
                .requestMatchers(HttpMethod.GET,
                    "/api/usuarios/**"
                ).hasRole("ADMIN")
                //POST permitido para Admin
                .requestMatchers(HttpMethod.POST,
                    "/api/usuarios/**"
                ).hasRole("ADMIN") 
                //PUT permitido para Admin
                .requestMatchers(HttpMethod.PUT,
                    "/api/usuarios/**"
                ).hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE,
                    "/api/usuarios/**"
                ).hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);
            
        return http.build();
    }
    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(
            JwtAuthenticationFilter filter) {
            
        FilterRegistrationBean<JwtAuthenticationFilter> registration =
                new FilterRegistrationBean<>(filter);
            
        registration.setEnabled(false);
        return registration;
    }
}
