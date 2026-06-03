package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.EstadoSesion;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Document(collection = "sesiones_grabacion")
public class SesionGrabacion {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Reserva reserva;

    @DBRef
    private Productor productor;

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private EstadoSesion estado = EstadoSesion.PROGRAMADA;
    private BigDecimal precioHora;
    private String notasProgreso;
    private List<String> archivosGenerados;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
}
