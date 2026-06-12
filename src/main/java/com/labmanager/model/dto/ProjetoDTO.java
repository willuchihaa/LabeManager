package com.labmanager.model.dto;

import java.util.Set;

public class ProjetoDTO {
    private Long id;
    private String nome;
    private String descricao;
    private String imagemUrl;
    private String repoLink;
    private String status;
    private Set<Long> membroIds;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

    public String getRepoLink() { return repoLink; }
    public void setRepoLink(String repoLink) { this.repoLink = repoLink; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Set<Long> getMembroIds() { return membroIds; }
    public void setMembroIds(Set<Long> membroIds) { this.membroIds = membroIds; }
}
