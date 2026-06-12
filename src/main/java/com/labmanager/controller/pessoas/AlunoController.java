package com.labmanager.controller.pessoas;

import com.labmanager.model.Aluno;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    private final com.labmanager.services.AlunoService service;

    public AlunoController(com.labmanager.services.AlunoService service) {
        this.service = service;

    }

    @GetMapping
    public List<Aluno> getAll() { 
        
        return service.findAll(); 
    }

    @GetMapping("/{id}")
    public Aluno getById(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Aluno create(@RequestBody Aluno aluno) {
        return service.save(aluno);
    }

    @PutMapping("/{id}")
    public Aluno update(@PathVariable Long id, @RequestBody Aluno aluno) {
        aluno.setId(id);
        return service.save(aluno);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
