package com.seguros.cotizador.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice 
public class GlobalExceptionHandler {
        @ExceptionHandler(RecursoDuplicadoException.class)
        public ResponseEntity<ErrorResponse> recursoDuplicado(
                RecursoDuplicadoException exception,
                HttpServletRequest request
        ){
        String message = exception.getMessage();
        String path = request.getRequestURI();

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setTimestamp(LocalDateTime.now());
        errorResponse.setStatus(HttpStatus.CONFLICT.value());
        errorResponse.setError(HttpStatus.CONFLICT.getReasonPhrase());
        errorResponse.setMessage(message);
        errorResponse.setPath(path);

        return ResponseEntity
                .status(errorResponse.getStatus())
                .body(errorResponse);
        }

        @ExceptionHandler(RecursoNoEncontradoException.class)
        public ResponseEntity<ErrorResponse> recursoNoEncontrado(
                RecursoNoEncontradoException exception,
                HttpServletRequest request
        ){
        String message = exception.getMessage();
        String path = request.getRequestURI();

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setTimestamp(LocalDateTime.now());
        errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
        errorResponse.setError(HttpStatus.NOT_FOUND.getReasonPhrase());
        errorResponse.setMessage(message);
        errorResponse.setPath(path);

        return ResponseEntity
                .status(errorResponse.getStatus())
                .body(errorResponse);
        }
}
