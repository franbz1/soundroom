package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.DashboardAdminResponseDTO;
import com.disenofinal.soundroom.enums.AccionUsuario;

public interface PanelAdministracionService {
    DashboardAdminResponseDTO cargarMetricasDashboard();
    Boolean ejecutarAccionSobreCuenta(String id, AccionUsuario accion);
    String generarReporteConsolidado();
}
