package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.DashboardAdminResponseDTO;
import com.disenofinal.soundroom.entities.Usuario;
import com.disenofinal.soundroom.enums.AccionUsuario;
import com.disenofinal.soundroom.enums.EstadoCuenta;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.ReservaRepository;
import com.disenofinal.soundroom.repositories.SalaRepository;
import com.disenofinal.soundroom.repositories.UsuarioRepository;
import com.disenofinal.soundroom.services.PanelAdministracionService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PanelAdministracionServiceImpl implements PanelAdministracionService {

    private final UsuarioRepository usuarioRepository;
    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;

    @Override
    public DashboardAdminResponseDTO cargarMetricasDashboard() {
        LocalDate fechaFin = LocalDate.now();
        LocalDate fechaInicio = fechaFin.minusDays(30);
        long totalUsuarios = usuarioRepository.count();
        long totalReservasMes = reservaRepository.findByFechaBetween(fechaInicio, fechaFin).size();
        long totalReservasHoy = reservaRepository.findByFechaBetween(LocalDate.now(), LocalDate.now()).size();
        long totalSalas = salaRepository.count();

        DashboardAdminResponseDTO dashboard = new DashboardAdminResponseDTO();
        dashboard.setTotalUsuarios(totalUsuarios);
        dashboard.setTotalReservasMes(totalReservasMes);
        dashboard.setTotalReservasHoy(totalReservasHoy);
        dashboard.setTotalSalas(totalSalas);
        dashboard.setTotalProductores(0L);
        dashboard.setIngresosMes(0.0);
        dashboard.setOcupacionPromedio(0.0);
        dashboard.setCalificacionesPendientes(0L);
        return dashboard;
    }

    @Override
    public Boolean ejecutarAccionSobreCuenta(String id, AccionUsuario accion) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuario no encontrado"));

        switch (accion) {
            case ACTIVAR -> usuario.setEstadoCuenta(EstadoCuenta.ACTIVA);
            case SUSPENDER -> usuario.setEstadoCuenta(EstadoCuenta.SUSPENDIDA);
            case ELIMINAR -> usuario.setEstadoCuenta(EstadoCuenta.ELIMINADA);
            case RESTABLECER_CONTRASENIA -> {
                // logica de restablecimiento simulada
            }
            case CAMBIAR_NIVEL_ACCESO -> {
                // logica de cambio de nivel simulada
            }
            default -> throw new BusinessException("Accion no soportada");
        }

        usuarioRepository.save(usuario);
        return true;
    }

    @Override
    public String generarReporteConsolidado() {
        return "Reporte consolidado generado exitosamente.";
    }
}
