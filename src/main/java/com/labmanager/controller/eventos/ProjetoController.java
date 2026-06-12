package com.labmanager.controller.eventos;

import com.labmanager.model.Projeto;
import com.labmanager.services.ProjetoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projetos")
public class ProjetoController {

    private final ProjetoService service;

    public ProjetoController(ProjetoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Projeto> findAll() {
        return service.findAll(false);
    }

    @GetMapping("/{id}")
    public Projeto findById(@PathVariable Long id) {
        return service.findById(id, false).orElse(null);
    }

    @PostMapping
    public Projeto create(@RequestBody Projeto projeto) {
        return service.save(projeto, false);
    }

    @PutMapping("/{id}")
    public Projeto update(@PathVariable Long id, @RequestBody Projeto projeto) {
        projeto.setId(id);
        return service.save(projeto, false);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id, false);
    }
}
