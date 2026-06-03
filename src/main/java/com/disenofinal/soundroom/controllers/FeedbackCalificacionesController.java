package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.CalificacionReservaDTO;
import com.disenofinal.soundroom.dto.CalificarSesionRequestDTO;
import com.disenofinal.soundroom.dto.CalificacionResponseDTO;
import com.disenofinal.soundroom.dto.ResponderCalificacionRequestDTO;
import com.disenofinal.soundroom.dto.ResponseFeedbackYCalificacionRequestDTO;
import com.disenofinal.soundroom.services.FeedbackCalificacionesService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/feedback")
@RequiredArgsConstructor
public class FeedbackCalificacionesController {

    private final FeedbackCalificacionesService feedbackCalificacionesService;

    @PostMapping("/reserva/{id}")
    public ResponseEntity<CalificacionReservaDTO> crearCalificacionReserva(
            @PathVariable UUID id,
            @RequestBody CalificarSesionRequestDTO dto) {
        CalificacionReservaDTO response = feedbackCalificacionesService.registrarCalificacionSesion(id.toString(), dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sesion/{id}")
    public ResponseEntity<ResponseFeedbackYCalificacionRequestDTO> recuperarCalificaciones(@PathVariable UUID id) {
        ResponseFeedbackYCalificacionRequestDTO response = feedbackCalificacionesService.obtenerDetalleCalificacionesSesion(id.toString());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/calificacion/{id}/respuesta")
    public ResponseEntity<CalificacionReservaDTO> responderCalificacion(
            @PathVariable UUID id,
            @RequestBody ResponderCalificacionRequestDTO dto) {
        CalificacionReservaDTO response = feedbackCalificacionesService.responderCalificacion(id.toString(), dto);
        return ResponseEntity.ok(response);
    }
}
