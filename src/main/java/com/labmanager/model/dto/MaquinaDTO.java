package com.labmanager.model.dto;

import java.util.List;

import com.labmanager.model.Peca;

public class MaquinaDTO {

    private Long id;
    private String tombo;
    private String nome;
    private String descricao;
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
    public void setPecas(List<Peca> pecas) { this.pecas = pecas; }
}
