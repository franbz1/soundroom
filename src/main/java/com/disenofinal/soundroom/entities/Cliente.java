package com.disenofinal.soundroom.entities;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "usuarios")
public class Cliente extends Usuario {

    private String telefono;
    private String direccion;
    private Integer cantidadReservas = 0;
    private Double promedioCalificacion = 0.0;
}
