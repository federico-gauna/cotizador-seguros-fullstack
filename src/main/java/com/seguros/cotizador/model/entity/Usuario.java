package com.seguros.cotizador.model.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity 
@Table(name = "Usuarios")
public class Usuario {
    @Id 
    @SequenceGenerator(
        name = "usuario_seq",
        sequenceName = "usuario_seq",
        allocationSize = 1
    )
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "usuario_seq"
    )
    private Long id;
    @NotBlank(message = "El nombre del usuario es obligatorio")
    @Size(max = 100, message = "El nombre del usuario no puede tener mas de 100 caracteres")
    @Column(name = "nombre_usuario", nullable = false, length = 100)
    private String nombre;
    @NotBlank(message = "El apellido del usuario es obligatorio")
    @Size(max = 100, message = "El apellido del usuario no puede tener mas de 100 caracteres")
    @Column(name = "apellido_usuario", nullable = false, length = 100)
    private String apellido;
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser valida")
    @Column(name = "fecha_de_nacimiento", nullable = false)
    private LocalDate fechaDeNacimiento;
    @NotBlank(message = "El domicilio del usuario es obligatorio")
    @Size(max = 200, message = "El domicilio del usuario no puede tener mas de 200 caracteres")
    @Column(name = "domicilio_usuario", nullable = false, length = 200)
    private String domicilio;
    @NotBlank(message = "El correo electronico del usuario es obligatorio")
    @Email(message = "El correo electronico debe tener un formato valido")
    @Size(max = 100, message = "El correo electronico no puede tener mas de 100 caracteres")
    @Column(name = "correo_electronico_usuario", nullable = false, unique = true, length = 100)
    private String email;
    @NotBlank(message = "El dni del usuario es obligario")
    @Pattern(
            regexp = "\\d{7,8}",
            message = "El dni debe contener unicamente numeros y tener entre 7 y 8 digitos"
    )
    @Column(name = "dni_cliente", nullable = false, unique = true, length = 8)
    private String dni;
    @NotBlank(message = "La contraseña del usuario debe ser obligatoria")
    @Column(name = "password_hash", nullable = false, length = 255)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "rol_usuario", nullable = false)
    private Rol rol;
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public Rol getRol() {
        return rol;
    }
    public void setRol(Rol rol) {
        this.rol = rol;
    }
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
    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }
    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }
    
}
