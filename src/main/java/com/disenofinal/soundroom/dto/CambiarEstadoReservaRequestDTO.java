package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.EstadoReserva;
import lombok.Data;

@Data
public class CambiarEstadoReservaRequestDTO {
    private EstadoReserva estado;
    private String motivo;
}
