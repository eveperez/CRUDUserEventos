package com.mx.EventosSeg.dto;

import lombok.Data;

@Data
public class EventoResponseDTO {

    private int id;
    private String nombre;
    private String lugar;
    private String fecha;
    private double precio;
    private int capacidad;

}