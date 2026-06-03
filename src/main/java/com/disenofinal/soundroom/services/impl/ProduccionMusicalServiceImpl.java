package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.ActualizarSesionRequestDTO;
import com.disenofinal.soundroom.dto.DtoSesion;
import com.disenofinal.soundroom.dto.IniciarSesionRequestDTO;
import com.disenofinal.soundroom.dto.SesionResponseDTO;
import com.disenofinal.soundroom.entities.Productor;
import com.disenofinal.soundroom.entities.Reserva;
import com.disenofinal.soundroom.entities.SesionGrabacion;
import com.disenofinal.soundroom.enums.EstadoReserva;
import com.disenofinal.soundroom.enums.EstadoSesion;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.ProductorRepository;
import com.disenofinal.soundroom.repositories.ReservaRepository;
import com.disenofinal.soundroom.repositories.SesionGrabacionRepository;
import com.disenofinal.soundroom.services.ProduccionMusicalService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProduccionMusicalServiceImpl implements ProduccionMusicalService {

    private final SesionGrabacionRepository sesionGrabacionRepository;
    private final ReservaRepository reservaRepository;
    private final ProductorRepository productorRepository;

    @Override
    public SesionResponseDTO registrarInicioProduccion(IniciarSesionRequestDTO dto) {
        Reserva reserva = reservaRepository.findById(dto.getReservaId())
                .orElseThrow(() -> new BusinessException("Reserva no encontrada"));

        if (reserva.getEstado() != EstadoReserva.CONFIRMADA && reserva.getEstado() != EstadoReserva.PENDIENTE) {
            throw new BusinessException("La reserva no esta en estado valido para iniciar sesion");
        }

        Productor productor = productorRepository.findById(dto.getProductorId())
                .orElseThrow(() -> new BusinessException("Productor no encontrado"));

        SesionGrabacion sesion = new SesionGrabacion();
        sesion.setReserva(reserva);
        sesion.setProductor(productor);
        sesion.setFechaHoraInicio(java.time.LocalDateTime.now());
        sesion.setEstado(EstadoSesion.EN_PROGRESO);
        sesion.setPrecioHora(reserva.getSala() != null ? reserva.getSala().getPrecioHora() : BigDecimal.ZERO);

        reserva.setEstado(EstadoReserva.EN_PROGRESO);
        reservaRepository.save(reserva);

        SesionGrabacion guardada = sesionGrabacionRepository.save(sesion);
        return toResponse(guardada);
    }

    @Override
    public SesionResponseDTO registrarProgresoSesion(String id, ActualizarSesionRequestDTO dto) {
        SesionGrabacion sesion = sesionGrabacionRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Sesion no encontrada"));

        if (sesion.getEstado() == EstadoSesion.COMPLETADA || sesion.getEstado() == EstadoSesion.CANCELADA) {
            throw new BusinessException("No se puede actualizar una sesion completada o cancelada");
        }

        sesion.setNotasProgreso(dto.getNotasProgreso());
        sesion.setArchivosGenerados(dto.getArchivosGenerados());
        sesion.setFechaActualizacion(java.time.LocalDateTime.now());

        SesionGrabacion actualizada = sesionGrabacionRepository.save(sesion);
        return toResponse(actualizada);
    }

    @Override
    public DtoSesion obtenerDetalleSesionProductor(String id) {
        SesionGrabacion sesion = sesionGrabacionRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Sesion no encontrada"));
        return toDtoSesion(sesion);
    }

    @Override
    public SesionResponseDTO modificarPrecioHora(String id, BigDecimal precio) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("El precio por hora debe ser mayor a cero");
        }

        SesionGrabacion sesion = sesionGrabacionRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Sesion no encontrada"));

        sesion.setPrecioHora(precio);
        sesion.setFechaActualizacion(java.time.LocalDateTime.now());

        SesionGrabacion actualizada = sesionGrabacionRepository.save(sesion);
        return toResponse(actualizada);
    }

    @Override
    public List<Productor> buscarCatalogoProductores() {
        return productorRepository.findAll();
    }

    private SesionResponseDTO toResponse(SesionGrabacion entity) {
        SesionResponseDTO dto = new SesionResponseDTO();
        dto.setId(entity.getId());
        dto.setReservaId(entity.getReserva() != null ? entity.getReserva().getId() : null);
        dto.setProductorId(entity.getProductor() != null ? entity.getProductor().getId() : null);
        dto.setProductorNombre(entity.getProductor() != null ? entity.getProductor().getNombre() + " " + entity.getProductor().getApellido() : null);
        dto.setFechaHoraInicio(entity.getFechaHoraInicio());
        dto.setFechaHoraFin(entity.getFechaHoraFin());
        dto.setEstado(entity.getEstado());
        dto.setPrecioHora(entity.getPrecioHora());
        dto.setNotasProgreso(entity.getNotasProgreso());
        dto.setArchivosGenerados(entity.getArchivosGenerados());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }

    private DtoSesion toDtoSesion(SesionGrabacion entity) {
        DtoSesion dto = new DtoSesion();
        dto.setId(entity.getId());
        dto.setReservaId(entity.getReserva() != null ? entity.getReserva().getId() : null);
        dto.setClienteNombre(entity.getReserva() != null && entity.getReserva().getCliente() != null
                ? entity.getReserva().getCliente().getNombre() + " " + entity.getReserva().getCliente().getApellido()
                : null);
        dto.setProductorId(entity.getProductor() != null ? entity.getProductor().getId() : null);
        dto.setProductorNombre(entity.getProductor() != null ? entity.getProductor().getNombre() + " " + entity.getProductor().getApellido() : null);
        dto.setFechaHoraInicio(entity.getFechaHoraInicio());
        dto.setFechaHoraFin(entity.getFechaHoraFin());
        dto.setEstado(entity.getEstado());
        dto.setPrecioHora(entity.getPrecioHora());
        dto.setNotasProgreso(entity.getNotasProgreso());
        dto.setArchivosGenerados(entity.getArchivosGenerados());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }
}
