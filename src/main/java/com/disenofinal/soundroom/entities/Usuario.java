package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.EstadoCuenta;
import com.disenofinal.soundroom.enums.NivelAcceso;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id = UUID.randomUUID().toString();

    private String email;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private String contrasenia;

    private EstadoCuenta estadoCuenta = EstadoCuenta.PENDIENTE_VERIFICACION;
    private NivelAcceso nivelAcceso = NivelAcceso.BASICO;

    private LocalDateTime fechaRegistro = LocalDateTime.now();
    private LocalDateTime fechaUltimoAcceso;
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
}
