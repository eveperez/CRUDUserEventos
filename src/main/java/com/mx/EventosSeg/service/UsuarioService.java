package com.mx.EventosSeg.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.mx.EventosSeg.dao.IUsuarioDao;
import com.mx.EventosSeg.dominio.Usuario;
import com.mx.EventosSeg.dto.CambiarPasswordDTO;
import com.mx.EventosSeg.dto.UsuarioRequestDTO;
import com.mx.EventosSeg.dto.UsuarioResponseDTO;
import com.mx.EventosSeg.exception.ObjetoDuplicadoException;
import com.mx.EventosSeg.exception.ObjetoDataInvalidException;
import com.mx.EventosSeg.exception.ObjetoNotFoundException;

@Service
public class UsuarioService {

    @Autowired
    private IUsuarioDao dao;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UsuarioResponseDTO registrar(UsuarioRequestDTO dto) {
        dao.findByUsername(dto.getUsername()).ifPresent(u -> {
            throw new ObjetoDuplicadoException("El username ya esta en uso: " + dto.getUsername());
        });

        Usuario usuario = mapper.map(dto, Usuario.class);
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));

        return mapper.map(dao.save(usuario), UsuarioResponseDTO.class);
    }

    public String cambiarPassword(CambiarPasswordDTO dto) {
        Usuario usuario = dao.findByUsername(dto.getUsername())
            .orElseThrow(() -> new ObjetoNotFoundException("Usuario no encontrado: " + dto.getUsername()));

        // Verifica que la contraseña actual sea correcta
        if (!passwordEncoder.matches(dto.getPasswordActual(), usuario.getPassword())) {
            throw new ObjetoDataInvalidException("La contraseña actual es incorrecta");
        }

        // Verifica que la nueva contraseña sea diferente a la actual
        if (passwordEncoder.matches(dto.getPasswordNueva(), usuario.getPassword())) {
            throw new ObjetoDataInvalidException("La nueva contraseña no puede ser igual a la actual");
        }

        usuario.setPassword(passwordEncoder.encode(dto.getPasswordNueva()));
        dao.save(usuario);

        return "Contraseña actualizada exitosamente";
    }

    public UsuarioResponseDTO buscarPorUsername(String username) {
        Usuario u = dao.findByUsername(username)
            .orElseThrow(() -> new ObjetoNotFoundException("Usuario no encontrado: " + username));
        return mapper.map(u, UsuarioResponseDTO.class);
    }
}