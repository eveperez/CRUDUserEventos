package com.mx.EventosSeg.dto;

import com.mx.EventosSeg.dominio.Rol;
import lombok.Data;

@Data
public class UsuarioResponseDTO {

    private int id;
    private String username;
    private Rol rol;

}