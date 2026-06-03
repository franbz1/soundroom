package com.disenofinal.soundroom.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TipoNotificacion {
    RESERVA_CONFIRMADA,
    RESERVA_CANCELADA,
    PAGO_RECIBIDO,
    PAGO_RECHAZADO,
    SESION_INICIADA,
    CALIFICACION_RECIBIDA,
    RECORDATORIO,
    PROMOCION,
    SISTEMA;
}
