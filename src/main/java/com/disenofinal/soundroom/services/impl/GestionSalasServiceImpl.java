package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.CrearSalaRequestDTO;
import com.disenofinal.soundroom.dto.SalaResponseDTO;
import com.disenofinal.soundroom.entities.Sala;
import com.disenofinal.soundroom.enums.EstadoSala;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.SalaRepository;
import com.disenofinal.soundroom.services.GestionSalasService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GestionSalasServiceImpl implements GestionSalasService {

    private final SalaRepository salaRepository;

    @Override
    public SalaResponseDTO crearSala(CrearSalaRequestDTO dto) {
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new BusinessException("El nombre de la sala es obligatorio");
        }
        if (dto.getSucursalId() == null || dto.getSucursalId().isBlank()) {
            throw new BusinessException("El id de sucursal es obligatorio");
        }

        Sala sala = toEntity(dto);
        Sala guardada = salaRepository.save(sala);
        return toResponse(guardada);
    }

    @Override
    public SalaResponseDTO modificarSala(String id, CrearSalaRequestDTO dto) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Sala no encontrada"));

        sala.setNombre(dto.getNombre());
        sala.setSucursalId(dto.getSucursalId());
        sala.setTipo(dto.getTipo());
        sala.setCapacidad(dto.getCapacidad());
        sala.setDescripcion(dto.getDescripcion());
        sala.setDescripcionPerfil(dto.getDescripcionPerfil());
        sala.setCalificacionMinima(dto.getCalificacionMinima());
        sala.setPrecioHora(dto.getPrecioHora());
        sala.setEquipamiento(dto.getEquipamiento());
        sala.setFechaActualizacion(java.time.LocalDateTime.now());

        Sala actualizada = salaRepository.save(sala);
        return toResponse(actualizada);
    }

    @Override
    public List<Sala> listarSalas() {
        return salaRepository.findAll();
    }

    @Override
    public SalaResponseDTO obtenerSalaPorId(String id) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Sala no encontrada"));
        return toResponse(sala);
    }

    @Override
    public void eliminarSala(String id) {
        if (!salaRepository.existsById(id)) {
            throw new BusinessException("Sala no encontrada");
        }
        salaRepository.deleteById(id);
    }

    private Sala toEntity(CrearSalaRequestDTO dto) {
        Sala sala = new Sala();
        sala.setNombre(dto.getNombre());
        sala.setSucursalId(dto.getSucursalId());
        sala.setTipo(dto.getTipo());
        sala.setCapacidad(dto.getCapacidad());
        sala.setDescripcion(dto.getDescripcion());
        sala.setDescripcionPerfil(dto.getDescripcionPerfil());
        sala.setCalificacionMinima(dto.getCalificacionMinima());
        sala.setPrecioHora(dto.getPrecioHora());
        sala.setEquipamiento(dto.getEquipamiento());
        sala.setEstado(EstadoSala.DISPONIBLE);
        return sala;
    }

    private SalaResponseDTO toResponse(Sala entity) {
        SalaResponseDTO dto = new SalaResponseDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setSucursalId(entity.getSucursalId());
        dto.setTipo(entity.getTipo());
        dto.setCapacidad(entity.getCapacidad());
        dto.setDescripcion(entity.getDescripcion());
        dto.setDescripcionPerfil(entity.getDescripcionPerfil());
        dto.setCalificacionMinima(entity.getCalificacionMinima());
        dto.setPrecioHora(entity.getPrecioHora());
        dto.setEstado(entity.getEstado());
        dto.setEquipamiento(entity.getEquipamiento());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }
}
