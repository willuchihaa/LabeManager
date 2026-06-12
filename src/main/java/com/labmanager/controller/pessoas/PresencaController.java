package com.labmanager.controller.pessoas;

import com.labmanager.model.Presenca;
import com.labmanager.services.PresencaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/presencas")
public class PresencaController {

    private final PresencaService service;

    public PresencaController(PresencaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Presenca> findAll() {
        return service.findAll(false); // futuramente: só admin usa isso
    }

    @PostMapping
    public Presenca create(@RequestBody Presenca presenca) {
        return service.save(presenca); // admin registra qualquer presença
    }

    @PutMapping("/{id}")
    public Presenca update(@PathVariable Long id, @RequestBody Presenca presenca) {
        presenca.setId(id);
        return service.save(presenca);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id, false);
    }
}
