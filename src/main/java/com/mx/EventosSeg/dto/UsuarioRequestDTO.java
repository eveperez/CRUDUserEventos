package com.mx.EventosSeg.dto;

import com.mx.EventosSeg.dominio.Rol;

import lombok.Data;

@Data
public class UsuarioRequestDTO {

	private String username;
	private String password;
	private Rol rol;

}

