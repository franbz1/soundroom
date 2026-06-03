package com.disenofinal.soundroom.dto;

import lombok.Data;

@Data
public class AuthenticationResponseDTO {
    private String token;
    private String tipo = "Bearer";
    private String email;
    private String nombreCompleto;
    private String rol;
}
