package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CrearReservaRequestDTO {
    private String usuarioId;
    private String productoId;
    private String salaId;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String observaciones;
}
