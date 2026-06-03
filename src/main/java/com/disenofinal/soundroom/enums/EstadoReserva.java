package com.disenofinal.soundroom.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum EstadoReserva {
    PENDIENTE,
    CONFIRMADA,
    CANCELADA,
    COMPLETADA,
    NO_SHOW,
    EN_PROGRESO;

}
