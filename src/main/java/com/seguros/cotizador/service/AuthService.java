package com.seguros.cotizador.service;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.seguros.cotizador.exception.RecursoDuplicadoException;
import com.seguros.cotizador.model.dto.LoginRequestDto;
import com.seguros.cotizador.model.dto.LoginResponseDto;
import com.seguros.cotizador.model.dto.RegisterRequestDto;
import com.seguros.cotizador.model.dto.RegisterResponseDto;
import com.seguros.cotizador.model.entity.Rol;
import com.seguros.cotizador.model.entity.Usuario;
import com.seguros.cotizador.model.entity.UsuarioDetails;
import com.seguros.cotizador.repository.UsuarioRepository;

@Service 
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public RegisterResponseDto registro(RegisterRequestDto requestDto){
        Usuario usuario = new Usuario();
        Optional<Usuario> usuarioDni =
            usuarioRepository.findByDni(requestDto.getDni());
        if(usuarioDni.isPresent()){
            throw new RecursoDuplicadoException("Ya existe un usuario registrado con ese dni");
        }
        Optional<Usuario> usuarioEmail =
            usuarioRepository.findByEmail(requestDto.getEmail());
        if(usuarioEmail.isPresent()){
            throw new RecursoDuplicadoException("Ya existe un usuario registrado con ese email");
        }
        usuario.setNombre(requestDto.getNombre());
        usuario.setApellido(requestDto.getApellido());
        usuario.setFechaDeNacimiento(requestDto.getFechaDeNacimiento());
        usuario.setDomicilio(requestDto.getDomicilio());
        usuario.setEmail(requestDto.getEmail());
        usuario.setDni(requestDto.getDni());
        usuario.setRol(Rol.USER);
        usuario.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        Usuario usuarioGuardado = new Usuario();
        usuarioGuardado = usuarioRepository.save(usuario);
        RegisterResponseDto responseDto = new RegisterResponseDto();

        responseDto.setId(usuarioGuardado.getId());
        responseDto.setNombre(usuarioGuardado.getNombre());
        responseDto.setApellido(usuarioGuardado.getApellido());
        responseDto.setEmail(usuario.getEmail());
        responseDto.setRol(usuario.getRol());

        return responseDto;
    }
    public LoginResponseDto login(LoginRequestDto requestDto){
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(requestDto.getEmail(), requestDto.getPassword());

        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        UsuarioDetails usuarioEncontrado = (UsuarioDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(usuarioEncontrado.getId());

        LoginResponseDto responseDTO = new LoginResponseDto();
        responseDTO.setToken(token);
        return responseDTO;
    }
}
