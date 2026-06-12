package com.labmanager.controller.eventos;

import com.labmanager.model.Edital;
import com.labmanager.services.EditalService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/editais")
public class EditalController {

    private final EditalService service;

    public EditalController(EditalService service) {
        this.service = service;
    }

    @GetMapping
    public List<Edital> getAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Edital getOne(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Edital create(@RequestBody Edital edital) {
        return service.save(edital);
    }

    @PutMapping("/{id}")
    public Edital update(@PathVariable Long id, @RequestBody Edital edital) {
        edital.setId(id);
        return service.save(edital);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
