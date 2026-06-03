package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CalificacionResponseDTO {
    private String id;
    private Integer puntuacion;
    private String comentario;
    private String clienteNombre;
    private String productorNombre;
    private LocalDateTime fechaCreacion;
}
