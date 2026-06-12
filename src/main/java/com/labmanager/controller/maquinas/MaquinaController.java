package com.labmanager.controller.maquinas;

import com.labmanager.model.Maquina;
import com.labmanager.services.MaquinaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maquinas")
public class MaquinaController {

    private final MaquinaService service;

    public MaquinaController(MaquinaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Maquina> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Maquina getOne(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Maquina create(@RequestBody Maquina maquina) {
        return service.save(maquina);
    }

    @PutMapping("/{id}")
    public Maquina update(@PathVariable Long id, @RequestBody Maquina maquina) {
        maquina.setId(id);
        return service.save(maquina);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
