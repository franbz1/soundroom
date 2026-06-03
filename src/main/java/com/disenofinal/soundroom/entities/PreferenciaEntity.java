package com.disenofinal.soundroom.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.UUID;

@Data
@Document(collection = "preferencias")
public class PreferenciaEntity {

    @Id
    private String id = UUID.randomUUID().toString();

    @DBRef
    private Usuario usuario;

    private Boolean notificacionesEmail = true;
    private Boolean notificacionesSms = false;
    private Boolean notificacionesPush = true;
    private String idiomaPreferido = "es";
    private List<String> generosMusicalesPreferidos;
    private String zonaHoraria = "America/Bogota";
}
