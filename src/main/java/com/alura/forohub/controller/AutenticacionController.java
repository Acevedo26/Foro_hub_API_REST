package com.alura.forohub.controller;

import com.alura.forohub.dto.DatosDto.*;
import com.alura.forohub.model.Usuario;
import com.alura.forohub.service.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@Tag(name = "Autenticación", description = "Endpoint para obtener el token JWT")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    @Operation(summary = "Autenticar usuario y obtener token JWT")
    public ResponseEntity<DatosTokenJWT> autenticar(
            @RequestBody @Valid DatosAutenticacion datos) {

        Authentication authToken = new UsernamePasswordAuthenticationToken(
                datos.email(), datos.contrasena());

        var usuarioAutenticado = authenticationManager.authenticate(authToken);
        var tokenJWT = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}
