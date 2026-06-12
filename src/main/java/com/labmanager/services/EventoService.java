package com.labmanager.services;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.labmanager.model.Evento;
import com.labmanager.repository.EventoRepository;

@Service
public class EventoService {

    private final EventoRepository repository;

    public EventoService(EventoRepository repository) {
        this.repository = repository;
    }

    public List<Evento> findAll() { return repository.findAll(); }

    public Optional<Evento> findById(Long id) { return repository.findById(id); }

    public Evento save(Evento e) { return repository.save(e); }

    public void deleteById(Long id) { repository.deleteById(id); }
}
