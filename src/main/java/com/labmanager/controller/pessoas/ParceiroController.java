package com.labmanager.controller.pessoas;

import com.labmanager.model.Parceiro;
import com.labmanager.services.ParceiroService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parceiros")
public class ParceiroController {

    private final ParceiroService service;

    public ParceiroController(ParceiroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Parceiro> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Parceiro getOne(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Parceiro create(@RequestBody Parceiro parceiro) {
        return service.save(parceiro);
    }

    @PutMapping("/{id}")
    public Parceiro update(@PathVariable Long id, @RequestBody Parceiro parceiro) {
        parceiro.setId(id);
        return service.save(parceiro);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
