package com.disenofinal.soundroom.services;

import com.disenofinal.soundroom.dto.AuthenticationResponseDTO;
import com.disenofinal.soundroom.dto.LoginRequestDTO;
import com.disenofinal.soundroom.dto.RegisterRequestDTO;
import com.disenofinal.soundroom.dto.ReinicioContraseniaRequestDTO;

public interface AuthenticationService {
    AuthenticationResponseDTO registrarUsuario(RegisterRequestDTO dto);
    AuthenticationResponseDTO login(LoginRequestDTO dto);
    Boolean cambiarContrasenia(ReinicioContraseniaRequestDTO dto);
}
