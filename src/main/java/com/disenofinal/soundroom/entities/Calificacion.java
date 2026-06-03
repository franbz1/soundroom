package com.disenofinal.soundroom.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Document(collection = "calificaciones")
public class Calificacion {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private SesionGrabacion sesion;

    @DBRef
    private Cliente cliente;

    @DBRef
    private Productor productor;

    private Integer puntuacion;
    private String comentario;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
