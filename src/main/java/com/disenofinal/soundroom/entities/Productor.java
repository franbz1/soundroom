package com.disenofinal.soundroom.entities;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "usuarios")
public class Productor extends Usuario {

    private String especialidad;
    private BigDecimal tarifaHora;
    private String biografia;
    private List<String> generosMusicales;
    private Double calificacionPromedio = 0.0;
    private Integer totalSesiones = 0;
    private Boolean disponible = true;
}
