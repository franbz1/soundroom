package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.util.List;

@Data
public class ResponseFeedbackYCalificacionRequestDTO {
    private String sesionId;
    private Double promedioPuntuacion;
    private Integer totalCalificaciones;
    private List<CalificacionReservaDTO> calificaciones;
}
