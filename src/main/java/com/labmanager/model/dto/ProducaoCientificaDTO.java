package com.labmanager.model.dto;

import java.time.LocalDate;

public class ProducaoCientificaDTO {
    private Long id;
    private String nomeArtigo;
    private String descricao;
    private String autores;
    private LocalDate dataPublicacao;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeArtigo() { return nomeArtigo; }
    public void setNomeArtigo(String nomeArtigo) { this.nomeArtigo = nomeArtigo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getAutores() { return autores; }
    public void setAutores(String autores) { this.autores = autores; }

    public LocalDate getDataPublicacao() { return dataPublicacao; }
    public void setDataPublicacao(LocalDate dataPublicacao) { this.dataPublicacao = dataPublicacao; }
}
