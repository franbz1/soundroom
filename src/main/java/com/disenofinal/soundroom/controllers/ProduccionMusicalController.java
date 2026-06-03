package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.ActualizarSesionRequestDTO;
import com.disenofinal.soundroom.dto.DtoSesion;
import com.disenofinal.soundroom.dto.IniciarSesionRequestDTO;
import com.disenofinal.soundroom.dto.SesionResponseDTO;
import com.disenofinal.soundroom.entities.Productor;
import com.disenofinal.soundroom.services.ProduccionMusicalService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/produccion")
@RequiredArgsConstructor
public class ProduccionMusicalController {

    private final ProduccionMusicalService produccionMusicalService;

    @PostMapping("/iniciarSesion")
    public ResponseEntity<SesionResponseDTO> iniciarSesion(@RequestBody IniciarSesionRequestDTO dto) {
        SesionResponseDTO response = produccionMusicalService.registrarInicioProduccion(dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/sesion/{id}")
    public ResponseEntity<SesionResponseDTO> actualizarSesion(
            @PathVariable UUID id,
            @RequestBody ActualizarSesionRequestDTO dto) {
        SesionResponseDTO response = produccionMusicalService.registrarProgresoSesion(id.toString(), dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/sesion/{id}/precioHora")
    public ResponseEntity<SesionResponseDTO> modificarPrecioHora(
            @PathVariable UUID id,
            @RequestParam BigDecimal precio) {
        SesionResponseDTO response = produccionMusicalService.modificarPrecioHora(id.toString(), precio);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/sesion/{id}")
    public ResponseEntity<DtoSesion> obtenerDetalleSesion(@PathVariable UUID id) {
        DtoSesion response = produccionMusicalService.obtenerDetalleSesionProductor(id.toString());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/productores")
    public ResponseEntity<List<Productor>> filtrarProductoresEspecialidad() {
        List<Productor> response = produccionMusicalService.buscarCatalogoProductores();
        return ResponseEntity.ok(response);
    }
}
