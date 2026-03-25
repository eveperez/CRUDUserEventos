package com.mx.EventosSeg.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mx.EventosSeg.dominio.Evento;

@Repository
public interface IEventoDao extends JpaRepository<Evento, Integer> {

}