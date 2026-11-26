package com.seguros.cotizador.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequestDto {
    @NotBlank(message = "El email del usuario es obligatorio")
    @Email(message = "El email debe tener un formato valido")
    @Size(max = 100, message = "El email no puede tener mas de 100 caracteres")
    private String email;
    @NotBlank(message = "La contraseña de usuario es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener minimo 8 caracteres")
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
