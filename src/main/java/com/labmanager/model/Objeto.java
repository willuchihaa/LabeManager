package com.labmanager.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Objeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Lob
    private String descricao;

    private String imagemUrl;
}
