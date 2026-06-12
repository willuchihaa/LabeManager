
package com.labmanager.model;

import jakarta.persistence.Entity;

@Entity
public class Aluno extends Pessoa {

    private String curso;

    public String Nome;

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public String getCurso() { 
        return curso; 
    }

    public void setCurso(String curso) { 
        this.curso = curso; 
    }

    public Aluno orElse(Object object) {
        return null;
    }
}
