package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.EstadoSala;
import com.disenofinal.soundroom.enums.TipoSala;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Document(collection = "salas")
public class Sala {

    @Id
    private String id = UUID.randomUUID().toString();

    private String nombre;
    private String sucursalId;
    private TipoSala tipo;
    private Integer capacidad;
    private String descripcion;
    private String descripcionPerfil;
    private BigDecimal calificacionMinima;
    private BigDecimal precioHora;
    private EstadoSala estado = EstadoSala.DISPONIBLE;
    private List<String> equipamiento;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
}
