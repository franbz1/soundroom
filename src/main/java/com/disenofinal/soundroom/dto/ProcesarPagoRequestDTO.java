package com.disenofinal.soundroom.dto;

import com.disenofinal.soundroom.enums.MetodoPago;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProcesarPagoRequestDTO {
    private BigDecimal monto;
    private MetodoPago metodoPago;
    private String referenciaTransaccion;
}
