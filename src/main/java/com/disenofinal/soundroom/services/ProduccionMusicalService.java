package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.ActualizarSesionRequestDTO;
import com.disenofinal.soundroom.dto.DtoSesion;
import com.disenofinal.soundroom.dto.IniciarSesionRequestDTO;
import com.disenofinal.soundroom.dto.SesionResponseDTO;
import com.disenofinal.soundroom.entities.Productor;

import java.math.BigDecimal;
import java.util.List;

public interface ProduccionMusicalService {
    SesionResponseDTO registrarInicioProduccion(IniciarSesionRequestDTO dto);
    SesionResponseDTO registrarProgresoSesion(String id, ActualizarSesionRequestDTO dto);
    DtoSesion obtenerDetalleSesionProductor(String id);
    SesionResponseDTO modificarPrecioHora(String id, BigDecimal precio);
    List<Productor> buscarCatalogoProductores();
}
