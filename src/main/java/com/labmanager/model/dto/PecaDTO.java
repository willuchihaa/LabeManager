package com.labmanager.model.dto;

import com.labmanager.model.Maquina;

public class PecaDTO {

    private Long id;
    private String descricao;
    private Maquina maquina;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public Maquina getMaquina() { return maquina; }
    public void setMaquina(Maquina maquina) { this.maquina = maquina; }
}
