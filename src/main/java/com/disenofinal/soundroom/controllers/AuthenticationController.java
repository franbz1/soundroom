package com.disenofinal.soundroom.controllers;

import com.disenofinal.soundroom.dto.AuthenticationResponseDTO;
import com.disenofinal.soundroom.dto.LoginRequestDTO;
import com.disenofinal.soundroom.dto.RegisterRequestDTO;
import com.disenofinal.soundroom.dto.ReinicioContraseniaRequestDTO;
import com.disenofinal.soundroom.services.AuthenticationService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/autenticacion")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/registrar")
    public ResponseEntity<AuthenticationResponseDTO> registrarUsuario(@RequestBody RegisterRequestDTO dto) {
        AuthenticationResponseDTO response = authenticationService.registrarUsuario(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        AuthenticationResponseDTO response = authenticationService.login(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reiniciarContrasenia")
    public ResponseEntity<Boolean> reiniciarContrasenia(@RequestBody ReinicioContraseniaRequestDTO dto) {
        Boolean resultado = authenticationService.cambiarContrasenia(dto);
        return ResponseEntity.ok(resultado);
    }
}
