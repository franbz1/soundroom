package com.disenofinal.soundroom.dto;

import lombok.Data;

@Data
public class DashboardAdminResponseDTO {
    private Long totalUsuarios;
    private Long totalReservasMes;
    private Long totalReservasHoy;
    private Double ingresosMes;
    private Double ocupacionPromedio;
    private Long totalSalas;
    private Long totalProductores;
    private Long calificacionesPendientes;
}
