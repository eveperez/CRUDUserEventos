package com.mx.EventosSeg.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mx.EventosSeg.dao.IEventoDao;
import com.mx.EventosSeg.dominio.Evento;
import com.mx.EventosSeg.dto.EventoRequestDTO;
import com.mx.EventosSeg.dto.EventoResponseDTO;
import com.mx.EventosSeg.exception.ObjetoDataInvalidException;
import com.mx.EventosSeg.exception.ObjetoNotFoundException;

@Service
public class EventoService {

    @Autowired
    private IEventoDao dao;

    @Autowired
    private ModelMapper mapper;

    public List<EventoResponseDTO> listar() {
        return dao.findAll().stream().map(e -> mapper.map(e, EventoResponseDTO.class)).toList();
    }

    public EventoResponseDTO guardar(EventoRequestDTO dto) {
        if (dto.getCapacidad() > 1000) {
            throw new ObjetoDataInvalidException("La capacidad no puede ser mayor a 1000 personas");
        }
        if (dto.getPrecio() > 5000) {
            throw new ObjetoDataInvalidException("El precio no puede ser mayor a 50000");
        }
        Evento evento = mapper.map(dto, Evento.class);
        return mapper.map(dao.save(evento), EventoResponseDTO.class);
    }

    public EventoResponseDTO buscar(int id) {
        Evento e = dao.findById(id)
                .orElseThrow(() -> new ObjetoNotFoundException("Evento no encontrado con el id: " + id));
        return mapper.map(e, EventoResponseDTO.class);
    }

    public EventoResponseDTO editar(int id, EventoRequestDTO dto) {
        Evento e = dao.findById(id)
                .orElseThrow(() -> new ObjetoNotFoundException("Evento no encontrado con el id: " + id));
        if (dto.getCapacidad() > 1000) {
            throw new ObjetoDataInvalidException("La capacidad no puede ser mayor a 1000 personas");
        }
        if (dto.getPrecio() > 5000) {
            throw new ObjetoDataInvalidException("El precio no puede ser mayor a 5000");
        }
        e.setNombre(dto.getNombre());
        e.setLugar(dto.getLugar());
        e.setFecha(dto.getFecha());
        e.setPrecio(dto.getPrecio());
        e.setCapacidad(dto.getCapacidad());
        return mapper.map(dao.save(e), EventoResponseDTO.class);
    }

    public void eliminar(int id) {
        if (!dao.existsById(id)) {
            throw new ObjetoNotFoundException("Evento no encontrado con el id: " + id);
        }
        dao.deleteById(id);
    }

}