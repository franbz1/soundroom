package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.EstadoReserva;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class ReservaResponseDTO {
    private String id;
    private String clienteId;
    private String clienteNombre;
    private String salaId;
    private String salaNombre;
    private String productorId;
    private String productorNombre;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private EstadoReserva estado;
    private BigDecimal precioTotal;
    private String observaciones;
    private LocalDateTime fechaCreacion;
}
