package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.AccionUsuario;
import lombok.Data;

@Data
public class RealizarAccionRequestDTO {
    private AccionUsuario accion;
    private String motivo;
}
