package com.mx.EventosSeg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mx.EventosSeg.dto.CambiarPasswordDTO;
import com.mx.EventosSeg.dto.UsuarioRequestDTO;
import com.mx.EventosSeg.service.UsuarioService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("auth")
public class UsuarioWS {

    @Autowired
    private UsuarioService service;

    // Publico
    @PostMapping("registrar")
    public ResponseEntity<?> registrar(@Valid @RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.status(201).body(service.registrar(dto));
    }

    // Publico
    @PutMapping("cambiar-password")
    public ResponseEntity<?> cambiarPassword(@Valid @RequestBody CambiarPasswordDTO dto) {
        return ResponseEntity.ok(service.cambiarPassword(dto));
    }

}