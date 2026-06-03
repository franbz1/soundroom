package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.PagoResponseDTO;
import com.disenofinal.soundroom.dto.ProcesarPagoRequestDTO;
import com.disenofinal.soundroom.entities.Cliente;
import com.disenofinal.soundroom.entities.Pago;
import com.disenofinal.soundroom.entities.Reserva;
import com.disenofinal.soundroom.enums.EstadoPago;
import com.disenofinal.soundroom.enums.EstadoReserva;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.ClienteRepository;
import com.disenofinal.soundroom.repositories.PagoRepository;
import com.disenofinal.soundroom.repositories.ReservaRepository;
import com.disenofinal.soundroom.services.FacturacionPagosService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacturacionPagosServiceImpl implements FacturacionPagosService {

    private final PagoRepository pagoRepository;
    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;

    @Override
    public PagoResponseDTO procesarPagoReserva(String reservaId, ProcesarPagoRequestDTO dto) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new BusinessException("Reserva no encontrada"));

        if (dto.getMonto() == null || dto.getMonto().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new BusinessException("El monto debe ser mayor a cero");
        }

        Cliente cliente = clienteRepository.findById(reserva.getCliente().getId())
                .orElseThrow(() -> new BusinessException("Cliente no encontrado"));

        Pago pago = new Pago();
        pago.setReserva(reserva);
        pago.setCliente(cliente);
        pago.setMonto(dto.getMonto());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setReferenciaTransaccion(dto.getReferenciaTransaccion());
        pago.setEstado(EstadoPago.COMPLETADO);
        pago.setFechaPago(LocalDateTime.now());

        reserva.setEstado(EstadoReserva.CONFIRMADA);
        reservaRepository.save(reserva);

        Pago guardado = pagoRepository.save(pago);
        return toResponse(guardado);
    }

    @Override
    public List<PagoResponseDTO> consultarHistorialTransacciones(String id) {
        List<Pago> pagos = pagoRepository.findByClienteId(id);
        return pagos.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public PagoResponseDTO obtenerPagoPorId(String id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Pago no encontrado"));
        return toResponse(pago);
    }

    private PagoResponseDTO toResponse(Pago entity) {
        PagoResponseDTO dto = new PagoResponseDTO();
        dto.setId(entity.getId());
        dto.setReservaId(entity.getReserva() != null ? entity.getReserva().getId() : null);
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        dto.setClienteNombre(entity.getCliente() != null ? entity.getCliente().getNombre() + " " + entity.getCliente().getApellido() : null);
        dto.setMonto(entity.getMonto());
        dto.setMetodoPago(entity.getMetodoPago());
        dto.setEstado(entity.getEstado());
        dto.setReferenciaTransaccion(entity.getReferenciaTransaccion());
        dto.setFechaPago(entity.getFechaPago());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }
}
