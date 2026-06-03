package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.CrearReservaRequestDTO;
import com.disenofinal.soundroom.dto.ReservaResponseDTO;

import java.util.List;

public interface ReservasService {
    ReservaResponseDTO solicitarReserva(CrearReservaRequestDTO dto);
    List<ReservaResponseDTO> cancelarReserva(String id);
    List<ReservaResponseDTO> consultarCalendarioUsuario(String usuarioId);
    ReservaResponseDTO obtenerReservaPorId(String id);
}
