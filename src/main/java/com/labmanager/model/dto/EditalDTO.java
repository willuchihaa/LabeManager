package com.labmanager.model.dto;

import java.time.LocalDate;

public class EditalDTO {
    private Long id;
    private String titulo;
    private String link;
    private LocalDate prazo;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public LocalDate getPrazo() { return prazo; }
    public void setPrazo(LocalDate prazo) { this.prazo = prazo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
