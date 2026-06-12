package com.labmanager.controller.eventos;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.labmanager.model.Evento;
import com.labmanager.services.EventoService;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) { this.service = service; }

    @GetMapping
    public List<Evento> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Evento findById(@PathVariable Long id) { return service.findById(id).orElse(null); }

    @PostMapping
    public Evento save(@RequestBody Evento e) { return service.save(e); }

    @PutMapping("/{id}")
    public Evento update(@PathVariable Long id, @RequestBody Evento e) {
        e.setId(id);
        return service.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteById(id); }
}
