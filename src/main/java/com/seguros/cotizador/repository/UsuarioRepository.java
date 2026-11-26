package com.seguros.cotizador.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.seguros.cotizador.model.entity.Usuario;

@Repository 
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
    Optional<Usuario> findByDni(String dni);
    Optional<Usuario> findByEmail(String email);
}
