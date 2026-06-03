package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.EstadoReserva;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Document(collection = "reservas")
public class Reserva {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Cliente cliente;

    @DBRef
    private Sala sala;

    @DBRef
    private Productor productor;

    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private EstadoReserva estado = EstadoReserva.PENDIENTE;
    private BigDecimal precioTotal;
    private String observaciones;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
}
