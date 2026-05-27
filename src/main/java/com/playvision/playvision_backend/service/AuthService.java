package com.playvision.playvision_backend.service;

import com.playvision.playvision_backend.dto.AuthRequest;
import com.playvision.playvision_backend.dto.AuthResponse;
import com.playvision.playvision_backend.dto.RegisterRequest;
import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import com.playvision.playvision_backend.security.JwtUtil;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final EntrenadorRepository entrenadorRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(EntrenadorRepository entrenadorRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.entrenadorRepository = entrenadorRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse register(RegisterRequest request) {
        if (entrenadorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }
        Entrenador entrenador = new Entrenador();
        entrenador.setNombre(request.getNombre());
        entrenador.setEmail(request.getEmail());
        entrenador.setPassword(passwordEncoder.encode(request.getPassword()));
        entrenador.setNombreEquipo(request.getNombreEquipo());
        entrenadorRepository.save(entrenador);

        String token = jwtUtil.generateToken(entrenador.getEmail());
        return new AuthResponse(token, entrenador.getId(), entrenador.getNombre(),
                entrenador.getEmail(), entrenador.getNombreEquipo());
    }

    public AuthResponse login(AuthRequest request) {
        Entrenador entrenador = entrenadorRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Credenciales incorrectas"));

        if (!passwordEncoder.matches(request.getPassword(), entrenador.getPassword())) {
            throw new BadCredentialsException("Credenciales incorrectas");
        }

        String token = jwtUtil.generateToken(entrenador.getEmail());
        return new AuthResponse(token, entrenador.getId(), entrenador.getNombre(),
                entrenador.getEmail(), entrenador.getNombreEquipo());
    }
}
