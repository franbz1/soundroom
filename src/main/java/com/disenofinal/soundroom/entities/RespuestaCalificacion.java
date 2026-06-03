package com.disenofinal.soundroom.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Document(collection = "respuestas_calificacion")
public class RespuestaCalificacion {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Calificacion calificacion;

    @DBRef
    private Productor productor;

    private String respuesta;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
