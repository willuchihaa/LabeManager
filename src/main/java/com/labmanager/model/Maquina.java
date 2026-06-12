
package com.labmanager.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Maquina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tombo;
    private String nome;
    private String descricao;

    @OneToMany(mappedBy = "maquina", cascade = CascadeType.ALL)
    private List<Peca> pecas;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTombo() { return tombo; }
    public void setTombo(String tombo) { this.tombo = tombo; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Peca> getPecas() { return pecas; }
    public void setPecas(List<Peca> pecas) {
        this.pecas = pecas;
        if (pecas != null) {
            pecas.forEach(p -> p.setMaquina(this));
        }
    }
    public Maquina orElse(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'orElse'");
    }
}
