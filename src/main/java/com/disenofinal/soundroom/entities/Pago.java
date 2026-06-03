package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.EstadoPago;
import com.disenofinal.soundroom.enums.MetodoPago;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Document(collection = "pagos")
public class Pago {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Reserva reserva;

    @DBRef
    private Cliente cliente;

    private BigDecimal monto;
    private MetodoPago metodoPago;
    private EstadoPago estado = EstadoPago.PENDIENTE;
    private String referenciaTransaccion;
    private LocalDateTime fechaPago;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
