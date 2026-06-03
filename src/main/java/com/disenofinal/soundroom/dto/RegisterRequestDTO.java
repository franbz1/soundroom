package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RegisterRequestDTO {
    private String email;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private String contrasenia;
}
