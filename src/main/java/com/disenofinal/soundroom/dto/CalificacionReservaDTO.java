package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CalificacionReservaDTO {
    private String id;
    private String sesionId;
    private String clienteId;
    private String clienteNombre;
    private String productorId;
    private String productorNombre;
    private Integer puntuacion;
    private String comentario;
    private LocalDateTime fechaCreacion;
}
