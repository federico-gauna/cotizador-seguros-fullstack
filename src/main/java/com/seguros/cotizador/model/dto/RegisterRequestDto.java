package com.seguros.cotizador.model.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequestDto {
    @NotBlank(message = "El nombre del usuario es obligatorio")
    @Size(max = 100, message = "El nombre del usuario no puede tener mas de 100 caracteres")
    private String nombre;
    @NotBlank(message = "El apellido del usuario es obligatorio")
    @Size(max = 100, message = "El apellido del usuario no puede tener mas de 100 caracteres")
    private String apellido;
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser valida")
    private LocalDate fechaDeNacimiento;
    @NotBlank(message = "El domicilio del usuario es obligatorio")
    @Size(max = 200, message = "El domicilio del usuario no puede tener mas de 200 caracteres")
    private String domicilio;
    @NotBlank(message = "El correo electronico del usuario es obligatorio")
    @Email(message = "El correo electronico debe tener un formato valido")
    @Size(max = 100, message = "El correo electronico no puede tener mas de 100 caracteres")
    private String email;
    @NotBlank(message = "El dni del usuario es obligario")
    @Pattern(
            regexp = "\\d{7,8}",
            message = "El dni debe contener unicamente numeros y tener entre 7 y 8 digitos"
    )
    private String dni;
    @NotBlank(message = "La contraseña del usuario debe ser obligatoria")
    @Size(min = 8, message = "La contraseña del usuario debe de tener minimo 8 caracteres")
    private String password;

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getDomicilio() {
        return domicilio;
    }
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }
    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }
    
}
