package com.disenofinal.soundroom.entities;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@EqualsAndHashCode(callSuper = true)
@Document(collection = "usuarios")
public class Administrador extends Usuario {

    private String departamento;
    private Boolean accesoTotal = false;
    private String telefonoContacto;
}
