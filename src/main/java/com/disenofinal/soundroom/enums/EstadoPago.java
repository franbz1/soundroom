package com.disenofinal.soundroom.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum EstadoPago {
    PENDIENTE,
    COMPLETADO,
    RECHAZADO,
    REEMBOLSADO,
    CANCELADO,
    EN_PROCESO;

}
