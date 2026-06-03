package com.disenofinal.soundroom.entities;

import com.disenofinal.soundroom.enums.TipoNotificacion;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Document(collection = "notificaciones")
public class Notificacion {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Usuario usuario;

    private String titulo;
    private String mensaje;
    private TipoNotificacion tipo;
    private Boolean leida = false;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
