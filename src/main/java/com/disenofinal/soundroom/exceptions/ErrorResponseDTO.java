package com.disenofinal.soundroom.exceptions;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ErrorResponseDTO {

    private String codigo;
    private String mensaje;
    private LocalDateTime timestamp;
    private String ruta;
    private List<String> erroresDetalle;
}
