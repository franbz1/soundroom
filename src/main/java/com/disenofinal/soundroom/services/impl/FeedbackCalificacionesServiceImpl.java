package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.CalificacionReservaDTO;
import com.disenofinal.soundroom.dto.CalificarSesionRequestDTO;
import com.disenofinal.soundroom.dto.ResponderCalificacionRequestDTO;
import com.disenofinal.soundroom.dto.ResponseFeedbackYCalificacionRequestDTO;
import com.disenofinal.soundroom.entities.Calificacion;
import com.disenofinal.soundroom.entities.Cliente;
import com.disenofinal.soundroom.entities.Productor;
import com.disenofinal.soundroom.entities.RespuestaCalificacion;
import com.disenofinal.soundroom.entities.SesionGrabacion;
import com.disenofinal.soundroom.enums.EstadoSesion;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.CalificacionRepository;
import com.disenofinal.soundroom.repositories.ClienteRepository;
import com.disenofinal.soundroom.repositories.ProductorRepository;
import com.disenofinal.soundroom.repositories.ReservaRepository;
import com.disenofinal.soundroom.repositories.RespuestaCalificacionRepository;
import com.disenofinal.soundroom.repositories.SesionGrabacionRepository;
import com.disenofinal.soundroom.services.FeedbackCalificacionesService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedbackCalificacionesServiceImpl implements FeedbackCalificacionesService {

    private final CalificacionRepository calificacionRepository;
    private final SesionGrabacionRepository sesionGrabacionRepository;
    private final ClienteRepository clienteRepository;
    private final ProductorRepository productorRepository;
    private final ReservaRepository reservaRepository;
    private final RespuestaCalificacionRepository respuestaCalificacionRepository;

    @Override
    public CalificacionReservaDTO registrarCalificacionSesion(String reservaId, CalificarSesionRequestDTO dto) {
        if (dto.getPuntuacion() == null || dto.getPuntuacion() < 1 || dto.getPuntuacion() > 5) {
            throw new BusinessException("La puntuacion debe estar entre 1 y 5");
        }

        SesionGrabacion sesion = sesionGrabacionRepository.findById(dto.getSesionId())
                .orElseThrow(() -> new BusinessException("Sesion no encontrada"));

        if (sesion.getEstado() != EstadoSesion.COMPLETADA) {
            throw new BusinessException("Solo se pueden calificar sesiones completadas");
        }

        com.disenofinal.soundroom.entities.Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new BusinessException("Reserva no encontrada"));

        Cliente cliente = clienteRepository.findById(reserva.getCliente().getId())
                .orElseThrow(() -> new BusinessException("Cliente no encontrado"));

        Calificacion calificacion = new Calificacion();
        calificacion.setSesion(sesion);
        calificacion.setCliente(cliente);
        calificacion.setProductor(sesion.getProductor());
        calificacion.setPuntuacion(dto.getPuntuacion());
        calificacion.setComentario(dto.getComentario());

        Calificacion guardada = calificacionRepository.save(calificacion);
        return toDto(guardada);
    }

    @Override
    public ResponseFeedbackYCalificacionRequestDTO obtenerDetalleCalificacionesSesion(String id) {
        SesionGrabacion sesion = sesionGrabacionRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Sesion no encontrada"));

        List<Calificacion> calificaciones = calificacionRepository.findBySesionId(id);

        ResponseFeedbackYCalificacionRequestDTO response = new ResponseFeedbackYCalificacionRequestDTO();
        response.setSesionId(id);
        response.setTotalCalificaciones(calificaciones.size());

        if (!calificaciones.isEmpty()) {
            double promedio = calificaciones.stream()
                    .mapToInt(Calificacion::getPuntuacion)
                    .average()
                    .orElse(0.0);
            response.setPromedioPuntuacion(promedio);
        } else {
            response.setPromedioPuntuacion(0.0);
        }

        response.setCalificaciones(calificaciones.stream().map(this::toDto).collect(Collectors.toList()));
        return response;
    }

    @Override
    public CalificacionReservaDTO responderCalificacion(String calificacionId, ResponderCalificacionRequestDTO dto) {
        Calificacion calificacion = calificacionRepository.findById(calificacionId)
                .orElseThrow(() -> new BusinessException("Calificacion no encontrada"));

        Productor productor = productorRepository.findById(calificacion.getProductor().getId())
                .orElseThrow(() -> new BusinessException("Productor no encontrado"));

        RespuestaCalificacion respuesta = new RespuestaCalificacion();
        respuesta.setCalificacion(calificacion);
        respuesta.setProductor(productor);
        respuesta.setRespuesta(dto.getRespuesta());

        respuestaCalificacionRepository.save(respuesta);

        return toDto(calificacion);
    }

    private CalificacionReservaDTO toDto(Calificacion entity) {
        CalificacionReservaDTO dto = new CalificacionReservaDTO();
        dto.setId(entity.getId());
        dto.setSesionId(entity.getSesion() != null ? entity.getSesion().getId() : null);
        dto.setClienteId(entity.getCliente() != null ? entity.getCliente().getId() : null);
        dto.setClienteNombre(entity.getCliente() != null ? entity.getCliente().getNombre() + " " + entity.getCliente().getApellido() : null);
        dto.setProductorId(entity.getProductor() != null ? entity.getProductor().getId() : null);
        dto.setProductorNombre(entity.getProductor() != null ? entity.getProductor().getNombre() + " " + entity.getProductor().getApellido() : null);
        dto.setPuntuacion(entity.getPuntuacion());
        dto.setComentario(entity.getComentario());
        dto.setFechaCreacion(entity.getFechaCreacion());
        return dto;
    }
}
