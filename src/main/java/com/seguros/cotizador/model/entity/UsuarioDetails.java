package com.seguros.cotizador.model.entity;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class UsuarioDetails extends User {
    private final Long id;

    public UsuarioDetails(Usuario usuario) {
        super(
            usuario.getEmail(),
            usuario.getPassword(),
            List.of(new SimpleGrantedAuthority(
                "ROLE_" + usuario.getRol().name()
            ))
        );

        this.id = usuario.getId();
    }

    public Long getId() {
        return id;
    }
}
