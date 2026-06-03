package com.disenofinal.soundroom.dto;

import lombok.Data;

@Data
public class CalificarSesionRequestDTO {
    private Integer puntuacion;
    private String comentario;
    private String sesionId;
}
