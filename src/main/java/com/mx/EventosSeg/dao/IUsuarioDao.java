package com.mx.EventosSeg.dao;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mx.EventosSeg.dominio.Usuario;

@Repository
public interface IUsuarioDao extends JpaRepository<Usuario, Integer> {

    // Buscar usuario por su username
    Optional<Usuario> findByUsername(String username);

}