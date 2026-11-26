package com.seguros.cotizador.service;


import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service 
public class JwtService {
    @Value("${application.security.jwt.secret-key}")
    private String secretKey;

    @Value("${application.security.jwt.expiration}")
    private long jwtExpiration;

    private SecretKey getSignInKey() {
        //convierte la secret key en bytes
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        //construye el objeto secretKey
        return Keys.hmacShaKeyFor(keyBytes);
    }
    public String generateToken(UserDetails userDetails){
        return Jwts.builder()
                    //configura subject con userName(email)
                    .subject(userDetails.getUsername())
                    //tiempo actual
                    .issuedAt(new Date(System.currentTimeMillis()))
                    //configura expiracion
                    .expiration(new Date (System.currentTimeMillis() + jwtExpiration))
                    //firma el JWT con la clave configurada
                    .signWith(getSignInKey())
                    //termina de construir el jwt
                    .compact();
    }
    private Claims extractAllClaims(String token) {
                //parser prepara el lector del jwt
        return Jwts.parser()
                //le asigna la clave que debe usar para verificar la firma
                .verifyWith(getSignInKey())
                //construye el parser
                .build()
                //lee el jwt firmado y verifica la firma
                .parseSignedClaims(token)
                //devuelve los claims del payload
                .getPayload();
    }

    public String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }
    private Date extractExpiration(String token){
        return extractAllClaims(token).getExpiration();
    }
    private boolean isTokenExpired(String token){
        Date fechaDeVencimiento = extractExpiration(token);
        Date fechaActual = new Date();
        return fechaDeVencimiento.before(fechaActual);
    }

    public boolean isTokenValid(String token, UserDetails userDetails){
        String email = extractUsername(token);
        if(userDetails.getUsername().equals(email)){
            return !isTokenExpired(token);
        }else{
            return false;
        }
    }
}
