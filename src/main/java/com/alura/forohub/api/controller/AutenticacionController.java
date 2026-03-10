package com.alura.forohub.api.controller;

import com.alura.forohub.api.domain.usuario.DatosAutenticacion;
import com.alura.forohub.api.infra.security.DatosTokenJWT;
import com.alura.forohub.api.infra.security.TokenService;
import com.alura.forohub.api.domain.usuario.Usuario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;

    @PostMapping
    private ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datos){
        var autenticacionToken = new UsernamePasswordAuthenticationToken(datos.login(),datos.contrasena());
        var autenticacion = manager.authenticate(autenticacionToken);

        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());
        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));

    }

}
