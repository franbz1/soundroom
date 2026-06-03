package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.EstadoSala;
import com.disenofinal.soundroom.enums.TipoSala;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class SalaResponseDTO {
    private String id;
    private String nombre;
    private String sucursalId;
    private TipoSala tipo;
    private Integer capacidad;
    private String descripcion;
    private String descripcionPerfil;
    private BigDecimal calificacionMinima;
    private BigDecimal precioHora;
    private EstadoSala estado;
    private List<String> equipamiento;
    private LocalDateTime fechaCreacion;
}
