package com.disenofinal.soundroom.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum MetodoPago {
    TARJETA_CREDITO,
    TARJETA_DEBITO,
    TRANSFERENCIA_BANCARIA,
    PAYPAL,
    EFECTIVO,
    BILLETERA_DIGITAL;

}
