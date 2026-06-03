package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.PagoResponseDTO;
import com.disenofinal.soundroom.dto.ProcesarPagoRequestDTO;
import com.disenofinal.soundroom.services.FacturacionPagosService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class FacturacionPagosController {

    private final FacturacionPagosService facturacionPagosService;

    @PostMapping("/reserva/{id}")
    public ResponseEntity<PagoResponseDTO> procesarPagoReserva(
            @PathVariable UUID id,
            @RequestBody ProcesarPagoRequestDTO dto) {
        PagoResponseDTO response = facturacionPagosService.procesarPagoReserva(id.toString(), dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/historial/{id}")
    public ResponseEntity<List<PagoResponseDTO>> consultarHistorialTransacciones(@PathVariable UUID id) {
        List<PagoResponseDTO> response = facturacionPagosService.consultarHistorialTransacciones(id.toString());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoResponseDTO> obtenerPago(@PathVariable UUID id) {
        PagoResponseDTO response = facturacionPagosService.obtenerPagoPorId(id.toString());
        return ResponseEntity.ok(response);
    }
}
