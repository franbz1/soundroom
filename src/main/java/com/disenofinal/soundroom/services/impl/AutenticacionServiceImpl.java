package com.disenofinal.soundroom.services.impl;

import com.disenofinal.soundroom.dto.AuthenticationResponseDTO;
import com.disenofinal.soundroom.dto.LoginRequestDTO;
import com.disenofinal.soundroom.dto.RegisterRequestDTO;
import com.disenofinal.soundroom.dto.ReinicioContraseniaRequestDTO;
import com.disenofinal.soundroom.entities.Cliente;
import com.disenofinal.soundroom.enums.EstadoCuenta;
import com.disenofinal.soundroom.exceptions.BusinessException;
import com.disenofinal.soundroom.repositories.ClienteRepository;
import com.disenofinal.soundroom.repositories.UsuarioRepository;
import com.disenofinal.soundroom.services.AuthenticationService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AutenticacionServiceImpl implements AuthenticationService {

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthenticationResponseDTO registrarUsuario(RegisterRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("El email ya esta registrado");
        }

        Cliente cliente = new Cliente();
        cliente.setEmail(dto.getEmail());
        cliente.setNombre(dto.getNombre());
        cliente.setApellido(dto.getApellido());
        cliente.setFechaNacimiento(dto.getFechaNacimiento());
        cliente.setContrasenia(passwordEncoder.encode(dto.getContrasenia()));
        cliente.setEstadoCuenta(EstadoCuenta.ACTIVA);

        Cliente guardado = clienteRepository.save(cliente);
        return toResponse(guardado);
    }

    @Override
    public AuthenticationResponseDTO login(LoginRequestDTO dto) {
        Cliente cliente = clienteRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BusinessException("Credenciales invalidas"));

        if (!passwordEncoder.matches(dto.getContrasenia(), cliente.getContrasenia())) {
            throw new BusinessException("Credenciales invalidas");
        }

        return toResponse(cliente);
    }

    @Override
    public Boolean cambiarContrasenia(ReinicioContraseniaRequestDTO dto) {
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new BusinessException("El email es obligatorio");
        }

        Cliente cliente = clienteRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BusinessException("Usuario no encontrado"));

        cliente.setContrasenia(passwordEncoder.encode(dto.getContraseniaNueva()));
        clienteRepository.save(cliente);
        return true;
    }

    private AuthenticationResponseDTO toResponse(Cliente cliente) {
        AuthenticationResponseDTO response = new AuthenticationResponseDTO();
        response.setToken("jwt-token-simulado-" + cliente.getId());
        response.setEmail(cliente.getEmail());
        response.setNombreCompleto(cliente.getNombre() + " " + cliente.getApellido());
        response.setRol("CLIENTE");
        return response;
    }
}
