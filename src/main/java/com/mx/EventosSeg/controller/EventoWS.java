package com.mx.EventosSeg.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mx.EventosSeg.dto.EventoRequestDTO;
import com.mx.EventosSeg.service.EventoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("eventos")
public class EventoWS {

    @Autowired
    private EventoService service;

    // Publico
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Solo ROLE_USER puede guardar
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> guardar(@Valid @RequestBody EventoRequestDTO dto) {
        return ResponseEntity.status(201).body(service.guardar(dto));
    }

    // ROLE_USER y ROLE_ADMIN pueden buscar
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    // Solo ROLE_ADMIN puede editar
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> editar(@PathVariable int id, @Valid @RequestBody EventoRequestDTO dto) {
        return ResponseEntity.ok(service.editar(id, dto));
    }

    // Solo ROLE_ADMIN puede eliminar
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}