package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.EstadoSesion;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class DtoSesion {
    private String id;
    private String reservaId;
    private String clienteNombre;
    private String productorId;
    private String productorNombre;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private EstadoSesion estado;
    private BigDecimal precioHora;
    private String notasProgreso;
    private List<String> archivosGenerados;
    private LocalDateTime fechaCreacion;
}
