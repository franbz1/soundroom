package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.CalificarSesionRequestDTO;
import com.disenofinal.soundroom.dto.CalificacionReservaDTO;
import com.disenofinal.soundroom.dto.ResponderCalificacionRequestDTO;
import com.disenofinal.soundroom.dto.ResponseFeedbackYCalificacionRequestDTO;

public interface FeedbackCalificacionesService {
    CalificacionReservaDTO registrarCalificacionSesion(String reservaId, CalificarSesionRequestDTO dto);
    ResponseFeedbackYCalificacionRequestDTO obtenerDetalleCalificacionesSesion(String id);
    CalificacionReservaDTO responderCalificacion(String calificacionId, ResponderCalificacionRequestDTO dto);
}
