package com.mx.EventosSeg.dto;

import lombok.Data;

@Data
public class EventoRequestDTO {

    private String nombre;
    private String lugar;
    private String fecha;
    private double precio;
    private int capacidad;

}