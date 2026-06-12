package com.labmanager.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Entity
@Data
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Lob
    private String descricao;

    private String imagemUrl;

    private String repoLink; // visível apenas para Admins via sanitização no controller

    private String status;

    @ManyToMany
    private Set<Aluno> membros;
}
