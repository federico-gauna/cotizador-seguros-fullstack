package com.seguros.cotizador.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.seguros.cotizador.model.entity.Usuario;
import com.seguros.cotizador.repository.UsuarioRepository;
import com.seguros.cotizador.model.entity.UsuarioDetails;
@Service 
public class UserDetailsServiceImpl implements UserDetailsService{
    private final UsuarioRepository usuarioRepository;

    public UserDetailsServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        Usuario usuario = usuarioRepository
            .findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("usuario no encontrado"));
        
        return convertirAUserDetails(usuario);
    }
    public UsuarioDetails loadUserById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() ->
                new UsernameNotFoundException("Usuario no encontrado"));

        return convertirAUserDetails(usuario);
    }
    private UsuarioDetails convertirAUserDetails(Usuario usuario) {
        return new UsuarioDetails(usuario);
    }
}

