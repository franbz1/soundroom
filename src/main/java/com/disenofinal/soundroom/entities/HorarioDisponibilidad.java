package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.DiaSemana;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalTime;
import java.util.UUID;

@Data
@Document(collection = "horarios_disponibilidad")
public class HorarioDisponibilidad {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Sala sala;

    private DiaSemana diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private Boolean activo = true;
}
