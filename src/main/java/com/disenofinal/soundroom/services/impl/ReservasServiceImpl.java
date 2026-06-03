package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.CrearReservaRequestDTO;
import com.disenofinal.soundroom.dto.ReservaResponseDTO;
import com.disenofinal.soundroom.entities.Cliente;
import com.disenofinal.soundroom.entities.Productor;
import com.disenofinal.soundroom.entities.Reserva;
import com.disenofinal.soundroom.entities.Sala;
import com.disenofinal.soundroom.enums.EstadoReserva;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.ClienteRepository;
import com.disenofinal.soundroom.repositories.ProductorRepository;
import com.disenofinal.soundroom.repositories.ReservaRepository;
import com.disenofinal.soundroom.repositories.SalaRepository;
import com.disenofinal.soundroom.services.ReservasService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservasServiceImpl implements ReservasService {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final SalaRepository salaRepository;
    private final ProductorRepository productorRepository;

    @Override
    public ReservaResponseDTO solicitarReserva(CrearReservaRequestDTO dto) {
        validarDto(dto);

        Cliente cliente = clienteRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new BusinessException("Cliente no encontrado"));

        Sala sala = salaRepository.findById(dto.getSalaId())
                .orElseThrow(() -> new BusinessException("Sala no encontrada"));

        Productor productor = null;
        if (dto.getProductoId() != null && !dto.getProductoId().isBlank()) {
            productor = productorRepository.findById(dto.getProductoId())
                    .orElseThrow(() -> new BusinessException("Productor no encontrado"));
        }

        validarDisponibilidadSala(sala.getId(), dto.getFecha(), dto.getHoraInicio(), dto.getHoraFin());
        validarSolapamiento(sala.getId(), dto.getFecha(), dto.getHoraInicio(), dto.getHoraFin(), null);

        Reserva reserva = toEntity(dto, cliente, sala, productor);
        Reserva guardada = reservaRepository.save(reserva);

        return toResponse(guardada);
    }

    @Override
    public List<ReservaResponseDTO> cancelarReserva(String id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Reserva no encontrada"));

        if (reserva.getEstado() == EstadoReserva.COMPLETADA || reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new BusinessException("No se puede cancelar una reserva ya completada o cancelada");
        }

        reserva.setEstado(EstadoReserva.CANCELADA);
        reserva.setFechaActualizacion(java.time.LocalDateTime.now());
        reservaRepository.save(reserva);

        return reservaRepository.findByClienteId(reserva.getCliente().getId())
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservaResponseDTO> consultarCalendarioUsuario(String usuarioId) {
        List<Reserva> reservas = reservaRepository.findByClienteId(usuarioId);
        return reservas.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ReservaResponseDTO obtenerReservaPorId(String id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Reserva no encontrada"));
        return toResponse(reserva);
    }

    private void validarDto(CrearReservaRequestDTO dto) {
        if (dto.getUsuarioId() == null || dto.getUsuarioId().isBlank()) {
            throw new BusinessException("El id de usuario es obligatorio");
        }
        if (dto.getSalaId() == null || dto.getSalaId().isBlank()) {
            throw new BusinessException("El id de sala es obligatorio");
        }
        if (dto.getFecha() == null) {
            throw new BusinessException("La fecha es obligatoria");
        }
        if (dto.getHoraInicio() == null || dto.getHoraFin() == null) {
            throw new BusinessException("Las horas de inicio y fin son obligatorias");
        }
        if (!dto.getHoraFin().isAfter(dto.getHoraInicio())) {
            throw new BusinessException("La hora de fin debe ser posterior a la hora de inicio");
        }
        if (dto.getFecha().isBefore(LocalDate.now())) {
            throw new BusinessException("No se pueden crear reservas en fechas pasadas");
        }
    }

    private void validarDisponibilidadSala(String salaId, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() -> new BusinessException("Sala no encontrada"));
        if (sala.getEstado() == com.disenofinal.soundroom.enums.EstadoSala.MANTENIMIENTO || sala.getEstado() == com.disenofinal.soundroom.enums.EstadoSala.INACTIVA) {
            throw new BusinessException("La sala no esta disponible para reservas");
        }
    }

    private void validarSolapamiento(String salaId, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String reservaIdExcluir) {
        List<Reserva> reservasExistentes = reservaRepository.findBySalaIdAndFechaAndEstadoNot(
                salaId, fecha, EstadoReserva.CANCELADA);

        for (Reserva existente : reservasExistentes) {
            if (reservaIdExcluir != null && existente.getId().equals(reservaIdExcluir)) {
                continue;
            }

            boolean solapamiento = horaInicio.isBefore(existente.getHoraFin()) && horaFin.isAfter(existente.getHoraInicio());
            if (solapamiento) {
                throw new BusinessException("La sala ya tiene una reserva en el horario solicitado");
            }
        }
    }

    private Reserva toEntity(CrearReservaRequestDTO dto, Cliente cliente, Sala sala, Productor productor) {
        Reserva reserva = new Reserva();
        reserva.setCliente(cliente);
        reserva.setSala(sala);
        reserva.setProductor(productor);
        reserva.setFecha(dto.getFecha());
        reserva.setHoraInicio(dto.getHoraInicio());
        reserva.setHoraFin(dto.getHoraFin());
        reserva.setObservaciones(dto.getObservaciones());
        reserva.setEstado(EstadoReserva.PENDIENTE);

        if (sala.getPrecioHora() != null) {
            long horas = java.time.Duration.between(dto.getHoraInicio(), dto.getHoraFin()).toHours();
            if (horas < 1) horas = 1;
            reserva.setPrecioTotal(sala.getPrecioHora().multiply(java.math.BigDecimal.valueOf(horas)));
        }

        return reserva;
    }

    private ReservaResponseDTO toResponse(Reserva entity) {
        ReservaResponseDTO dto = new ReservaResponseDTO();
        dto.setId(entity.getId());
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        dto.setClienteNombre(entity.getCliente() != null ? entity.getCliente().getNombre() + " " + entity.getCliente().getApellido() : null);
        dto.setSalaId(entity.getSala() != null ? entity.getSala().getId() : null);
        dto.setSalaNombre(entity.getSala() != null ? entity.getSala().getNombre() : null);
        dto.setProductorId(entity.getProductor() != null ? entity.getProductor().getId() : null);
        dto.setProductorNombre(entity.getProductor() != null ? entity.getProductor().getNombre() + " " + entity.getProductor().getApellido() : null);
        dto.setFecha(entity.getFecha());
        dto.setHoraInicio(entity.getHoraInicio());
        dto.setHoraFin(entity.getHoraFin());
        dto.setEstado(entity.getEstado());
        dto.setPrecioTotal(entity.getPrecioTotal());
        dto.setObservaciones(entity.getObservaciones());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }
}
