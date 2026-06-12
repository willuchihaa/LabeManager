package com.labmanager.controller.pessoas;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.labmanager.model.Professor;
import com.labmanager.services.ProfessorService;

@RestController
@RequestMapping("/api/professores")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Professor> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Professor findById(@PathVariable Long id) {
        return service.findById(id).orElse(null);
    }

    @PostMapping
    public Professor save(@RequestBody Professor professor) {
        return service.save(professor, false);
    }

    @PutMapping("/{id}")
    public Professor update(@PathVariable Long id, @RequestBody Professor professor) {
        professor.setId(id);
        return service.save(professor, false);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id, false);
    }
}
