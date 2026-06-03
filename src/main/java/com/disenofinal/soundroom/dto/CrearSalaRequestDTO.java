package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.TipoSala;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CrearSalaRequestDTO {
    private String nombre;
    private String sucursalId;
    private BigDecimal calificacionMinima;
    private String descripcionPerfil;
    private TipoSala tipo;
    private Integer capacidad;
    private String descripcion;
    private BigDecimal precioHora;
    private List<String> equipamiento;
}
