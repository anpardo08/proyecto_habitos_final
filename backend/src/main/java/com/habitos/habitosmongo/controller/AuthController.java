package com.habitos.habitosmongo.controller;

import com.habitos.habitosmongo.model.Usuario;
import com.habitos.habitosmongo.repository.UsuarioRepository;
import com.habitos.habitosmongo.response.ApiResponse;
import com.habitos.habitosmongo.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ApiResponse<String> register(@RequestBody Usuario usuario) {
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            return new ApiResponse<>(400, "El email ya está registrado", null);
        }
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioRepository.save(usuario);
        return new ApiResponse<>(201, "Usuario registrado correctamente", null);
    }

    @PostMapping("/login")
    public ApiResponse<String> login(@RequestBody Map<String, String> credenciales) {
        String email = credenciales.get("email");
        String password = credenciales.get("password");

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (AuthenticationException e) {
            return new ApiResponse<>(401, "Email o contraseña incorrectos", null);
        }

        String token = jwtUtil.generarToken(email);
        return new ApiResponse<>(200, "Login exitoso", token);
    }
}