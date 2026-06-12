package com.labmanager.model.dto;

import java.time.LocalDateTime;

public class ReuniaoDTO {
    private Long id;
    private String titulo;
    private LocalDateTime dataHora;
    private String pauta;
    private String linkAta;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getPauta() { return pauta; }
    public void setPauta(String pauta) { this.pauta = pauta; }

    public String getLinkAta() { return linkAta; }
    public void setLinkAta(String linkAta) { this.linkAta = linkAta; }
}
