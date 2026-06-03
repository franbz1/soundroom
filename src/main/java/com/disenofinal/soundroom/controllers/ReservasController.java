package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.CrearReservaRequestDTO;
import com.disenofinal.soundroom.dto.ReservaResponseDTO;
import com.disenofinal.soundroom.services.ReservasService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservasController {

    private final ReservasService reservasService;

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> crearReserva(@RequestBody CrearReservaRequestDTO dto) {
        ReservaResponseDTO response = reservasService.solicitarReserva(dto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<List<ReservaResponseDTO>> cancelarReserva(@PathVariable UUID id) {
        List<ReservaResponseDTO> response = reservasService.cancelarReserva(id.toString());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/calendario/{usuarioId}")
    public ResponseEntity<List<ReservaResponseDTO>> consultarCalendario(@PathVariable UUID usuarioId) {
        List<ReservaResponseDTO> response = reservasService.consultarCalendarioUsuario(usuarioId.toString());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> obtenerReserva(@PathVariable UUID id) {
        ReservaResponseDTO response = reservasService.obtenerReservaPorId(id.toString());
        return ResponseEntity.ok(response);
    }
}
