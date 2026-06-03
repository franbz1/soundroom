package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.CrearSalaRequestDTO;
import com.disenofinal.soundroom.dto.SalaResponseDTO;
import com.disenofinal.soundroom.entities.Sala;

import java.util.List;

public interface GestionSalasService {
    SalaResponseDTO crearSala(CrearSalaRequestDTO dto);
    SalaResponseDTO modificarSala(String id, CrearSalaRequestDTO dto);
    List<Sala> listarSalas();
    SalaResponseDTO obtenerSalaPorId(String id);
    void eliminarSala(String id);
}
