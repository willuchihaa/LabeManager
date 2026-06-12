package com.labmanager.controller.objetos;

import com.labmanager.model.Objeto;
import com.labmanager.services.ObjetoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/objetos")
public class ObjetoController {

    private final ObjetoService service;

    public ObjetoController(ObjetoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Objeto> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Objeto getOne(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Objeto create(@RequestBody Objeto obj) {
        return service.save(obj);
    }

    @PutMapping("/{id}")
    public Objeto update(@PathVariable Long id, @RequestBody Objeto obj) {
        obj.setId(id);
        return service.save(obj);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
