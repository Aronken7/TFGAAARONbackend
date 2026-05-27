package com.playvision.playvision_backend.dto;

public class AuthResponse {
    private String token;
    private Long entrenadorId;
    private String nombre;
    private String email;
    private String nombreEquipo;

    public AuthResponse(String token, Long entrenadorId, String nombre, String email, String nombreEquipo) {
        this.token = token;
        this.entrenadorId = entrenadorId;
        this.nombre = nombre;
        this.email = email;
        this.nombreEquipo = nombreEquipo;
    }

    public String getToken() { return token; }
    public Long getEntrenadorId() { return entrenadorId; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getNombreEquipo() { return nombreEquipo; }
}
