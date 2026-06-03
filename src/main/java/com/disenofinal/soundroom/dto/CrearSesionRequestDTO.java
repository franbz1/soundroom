package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CrearSesionRequestDTO {
    private String reservaId;
    private String productorId;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private BigDecimal precioHora;
}
