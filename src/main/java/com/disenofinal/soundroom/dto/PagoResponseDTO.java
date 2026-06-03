package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.EstadoPago;
import com.disenofinal.soundroom.enums.MetodoPago;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PagoResponseDTO {
    private String id;
    private String reservaId;
    private String clienteId;
    private String clienteNombre;
    private BigDecimal monto;
    private MetodoPago metodoPago;
    private EstadoPago estado;
    private String referenciaTransaccion;
    private LocalDateTime fechaPago;
    private LocalDateTime fechaCreacion;
}
