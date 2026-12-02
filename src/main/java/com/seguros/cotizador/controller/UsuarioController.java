package com.seguros.cotizador.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seguros.cotizador.model.dto.UsuarioRequestDto;
import com.seguros.cotizador.model.dto.UsuarioResponseDto;
import com.seguros.cotizador.service.UsuarioService;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    @GetMapping()
    public ResponseEntity<List<UsuarioResponseDto>> listarUsuarios(){
        List<UsuarioResponseDto> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity
                .status(200)
                .body(usuarios);
    }

    @GetMapping("/{dni}")
    public ResponseEntity<UsuarioResponseDto> buscarUsuarioPorDni(
        @PathVariable String dni
    ){
        UsuarioResponseDto usuario = usuarioService.buscarPorDni(dni);
        return ResponseEntity
                .status(200)
                .body(usuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> actualizarUsuarioPorId(
        @PathVariable Long id,
        @Valid @RequestBody UsuarioRequestDto dto
    ){
        UsuarioResponseDto usuario = usuarioService.actualizarUsuario(id, dto);
        return ResponseEntity 
                    .status(200)
                    .body(usuario);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuarioPorid(
        @PathVariable Long id
    ){
        usuarioService.eliminarUsuario(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
