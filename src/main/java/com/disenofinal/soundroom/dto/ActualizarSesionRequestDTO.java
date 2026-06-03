package com.disenofinal.soundroom.dto;

import lombok.Data;

import java.util.List;

@Data
public class ActualizarSesionRequestDTO {
    private String notasProgreso;
    private List<String> archivosGenerados;
}
