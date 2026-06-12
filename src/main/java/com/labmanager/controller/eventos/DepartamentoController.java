package com.labmanager.controller.eventos;

import com.labmanager.model.Departamento;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {

    private final com.labmanager.services.DepartamentoService service;

    public DepartamentoController(com.labmanager.services.DepartamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Departamento> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Departamento getOne(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Departamento create(@RequestBody Departamento d) {
        return service.save(d);
    }

    @PutMapping("/{id}")
    public Departamento update(@PathVariable Long id, @RequestBody Departamento d) {
        d.setId(id);
        return service.save(d);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
