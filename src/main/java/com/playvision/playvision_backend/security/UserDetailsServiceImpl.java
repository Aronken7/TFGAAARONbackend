package com.playvision.playvision_backend.security;

import com.playvision.playvision_backend.entity.Entrenador;
import com.playvision.playvision_backend.repository.EntrenadorRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final EntrenadorRepository entrenadorRepository;

    public UserDetailsServiceImpl(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Entrenador entrenador = entrenadorRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Entrenador no encontrado: " + email));
        return User.withUsername(entrenador.getEmail())
                .password(entrenador.getPassword())
                .roles("ENTRENADOR")
                .build();
    }
}
