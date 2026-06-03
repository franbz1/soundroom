package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.DashboardAdminResponseDTO;
import com.disenofinal.soundroom.enums.AccionUsuario;
import com.disenofinal.soundroom.services.PanelAdministracionService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class PanelAdministracionController {

    private final PanelAdministracionService panelAdministracionService;

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardAdminResponseDTO> cargarMetricasDashboard() {
        DashboardAdminResponseDTO response = panelAdministracionService.cargarMetricasDashboard();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/cuenta/{id}")
    public ResponseEntity<Boolean> ejecutarAccionSobreCuenta(
            @PathVariable UUID id,
            @RequestParam AccionUsuario accion) {
        Boolean response = panelAdministracionService.ejecutarAccionSobreCuenta(id.toString(), accion);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/reporte")
    public ResponseEntity<String> generarReporteConsolidado() {
        String response = panelAdministracionService.generarReporteConsolidado();
        return ResponseEntity.ok(response);
    }
}
