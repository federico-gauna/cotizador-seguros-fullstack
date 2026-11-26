package com.seguros.cotizador.security;

import java.io.IOException;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.seguros.cotizador.service.JwtService;
import com.seguros.cotizador.service.UserDetailsServiceImpl;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;
    private final AuthenticationEntryPointJwt authenticationEntryPointJwt;

    public JwtAuthenticationFilter(JwtService jwtService, UserDetailsServiceImpl userDetailsService, AuthenticationEntryPointJwt authenticationEntryPointJwt) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.authenticationEntryPointJwt = authenticationEntryPointJwt;
    }

    @Override
    protected void doFilterInternal(
            //peticion que entra
            HttpServletRequest request,
            //respuesta a devolver
            HttpServletResponse response,
            //Cadena de filtros por la que debe seguir la peticion
            FilterChain filterChain)
            throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        //si no existe jwt que la peticion siga el proximo filtro
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        //si existe obtengo el jwt y lo guardo en un string
        String jwt = authHeader.substring(7);
        try {
            //extraigo el subject de los claims del jwt
            String email = jwtService.extractUsername(jwt);
            if(email != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null){
                UserDetails user = userDetailsService.loadUserByUsername(email);
                if(jwtService.isTokenValid(jwt, user)){
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(authenticationToken);
                }
            }
        }catch (JwtException | IllegalArgumentException | UsernameNotFoundException exception){
            BadCredentialsException badCredentialsException = new BadCredentialsException("Debe autenticarse para acceder a este recurso");
            authenticationEntryPointJwt.commence(request, response, badCredentialsException);
            return;
        }


        filterChain.doFilter(request, response);


    }
}