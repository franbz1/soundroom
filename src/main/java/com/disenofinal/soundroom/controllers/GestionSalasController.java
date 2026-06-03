package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.CrearSalaRequestDTO;
import com.disenofinal.soundroom.dto.SalaResponseDTO;
import com.disenofinal.soundroom.entities.Sala;
import com.disenofinal.soundroom.services.GestionSalasService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/salas")
@RequiredArgsConstructor
public class GestionSalasController {

    private final GestionSalasService gestionSalasService;

    @PostMapping
    public ResponseEntity<SalaResponseDTO> crearSala(@RequestBody CrearSalaRequestDTO dto) {
        SalaResponseDTO response = gestionSalasService.crearSala(dto);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalaResponseDTO> modificarSala(@PathVariable UUID id, @RequestBody CrearSalaRequestDTO dto) {
        SalaResponseDTO response = gestionSalasService.modificarSala(id.toString(), dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Sala>> listarSalas() {
        return ResponseEntity.ok(gestionSalasService.listarSalas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaResponseDTO> obtenerSala(@PathVariable UUID id) {
        SalaResponseDTO response = gestionSalasService.obtenerSalaPorId(id.toString());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSala(@PathVariable UUID id) {
        gestionSalasService.eliminarSala(id.toString());
        return ResponseEntity.noContent().build();
    }
}
