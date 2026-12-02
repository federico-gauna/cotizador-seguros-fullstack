package com.seguros.cotizador.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.seguros.cotizador.exception.RecursoDuplicadoException;
import com.seguros.cotizador.exception.RecursoNoEncontradoException;
import com.seguros.cotizador.model.dto.UsuarioRequestDto;
import com.seguros.cotizador.model.dto.UsuarioResponseDto;
import com.seguros.cotizador.model.entity.Usuario;
import com.seguros.cotizador.repository.UsuarioRepository;



@Service 
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    
    public List<UsuarioResponseDto> listarUsuarios(){
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<UsuarioResponseDto> responseDtos = new ArrayList<>();

        for(Usuario usuario : usuarios){
            UsuarioResponseDto responseDto = new UsuarioResponseDto();
            responseDto.setId(usuario.getId());
            responseDto.setNombre(usuario.getNombre());
            responseDto.setApellido(usuario.getApellido());
            responseDto.setFechaDeNacimiento(usuario.getFechaDeNacimiento());
            responseDto.setDomicilio(usuario.getDomicilio());
            responseDto.setEmail(usuario.getEmail());
            responseDto.setDni(usuario.getDni());
            responseDto.setRol(usuario.getRol()); 

            responseDtos.add(responseDto);
        }
        return responseDtos;
    }
    
    public UsuarioResponseDto buscarPorId(Long id){
        Usuario usuarioEncontrado =
                    usuarioRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no Encontrado"));
        UsuarioResponseDto responseDto = new UsuarioResponseDto();
        responseDto.setId(usuarioEncontrado.getId());
        responseDto.setNombre(usuarioEncontrado.getNombre());
        responseDto.setApellido(usuarioEncontrado.getApellido());
        responseDto.setFechaDeNacimiento(usuarioEncontrado.getFechaDeNacimiento());
        responseDto.setDomicilio(usuarioEncontrado.getDomicilio());
        responseDto.setEmail(usuarioEncontrado.getEmail());
        responseDto.setDni(usuarioEncontrado.getDni());
        responseDto.setRol(usuarioEncontrado.getRol());

        return responseDto;
    }
    public UsuarioResponseDto buscarPorDni(String dni){
        Usuario usuarioEncontrado =
                    usuarioRepository.findByDni(dni).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no Encontrado"));
        UsuarioResponseDto responseDto = new UsuarioResponseDto();
        responseDto.setId(usuarioEncontrado.getId());
        responseDto.setNombre(usuarioEncontrado.getNombre());
        responseDto.setApellido(usuarioEncontrado.getApellido());
        responseDto.setFechaDeNacimiento(usuarioEncontrado.getFechaDeNacimiento());
        responseDto.setDomicilio(usuarioEncontrado.getDomicilio());
        responseDto.setEmail(usuarioEncontrado.getEmail());
        responseDto.setDni(usuarioEncontrado.getDni());
        responseDto.setRol(usuarioEncontrado.getRol());

        return responseDto;
    }
    @Transactional 
    public UsuarioResponseDto actualizarUsuario(Long id, UsuarioRequestDto requestDto){
        Usuario usuario =
                    usuarioRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no Encontrado"));
        Optional<Usuario> usuarioConEseDni = 
                    usuarioRepository.findByDni(requestDto.getDni());

        if(usuarioConEseDni.isPresent()){
            Usuario usuarioEncontrado = usuarioConEseDni.get();
            if(!usuarioEncontrado.getId().equals(id)){
                throw new RecursoDuplicadoException("Ya existe otro cliente con ese dni");
            }
        }
        Optional<Usuario> usuarioConEseEmail = 
                    usuarioRepository.findByEmail(requestDto.getEmail());
        
        if(usuarioConEseEmail.isPresent()){
            Usuario usuarioEncontrado = usuarioConEseEmail.get();
            if(!usuarioEncontrado.getId().equals(id)){
                throw new RecursoDuplicadoException("Ya existe otro cliente con ese email");
            }
        }
        usuario.setNombre(requestDto.getNombre());
        usuario.setApellido(requestDto.getApellido());
        usuario.setFechaDeNacimiento(requestDto.getFechaDeNacimiento());
        usuario.setDomicilio(requestDto.getDomicilio());
        usuario.setEmail(requestDto.getEmail());
        usuario.setDni(requestDto.getDni());
        usuario.setRol(requestDto.getRol());

        Usuario usuarioActualizado = usuarioRepository.save(usuario);

        UsuarioResponseDto responseDto = new UsuarioResponseDto();
        responseDto.setId(usuarioActualizado.getId());
        responseDto.setNombre(usuarioActualizado.getNombre());
        responseDto.setApellido(usuarioActualizado.getApellido());
        responseDto.setFechaDeNacimiento(usuarioActualizado.getFechaDeNacimiento());
        responseDto.setDomicilio(usuarioActualizado.getDomicilio());
        responseDto.setEmail(usuarioActualizado.getEmail());
        responseDto.setDni(usuarioActualizado.getDni());;
        responseDto.setRol(usuarioActualizado.getRol());
        
        return responseDto;
    }
    @Transactional 
    public void eliminarUsuario(Long id){
        usuarioRepository.findById(id).orElseThrow(()-> new RecursoNoEncontradoException("Usuario no encontrado"));
        usuarioRepository.deleteById(id);
    }
}
