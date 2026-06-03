package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.PagoResponseDTO;
import com.disenofinal.soundroom.dto.ProcesarPagoRequestDTO;

import java.util.List;

public interface FacturacionPagosService {
    PagoResponseDTO procesarPagoReserva(String reservaId, ProcesarPagoRequestDTO dto);
    List<PagoResponseDTO> consultarHistorialTransacciones(String id);
    PagoResponseDTO obtenerPagoPorId(String id);
}
