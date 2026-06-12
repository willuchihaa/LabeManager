package com.labmanager.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class ProducaoCientifica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeArtigo;

    @Lob
    private String descricao;

    private String autores;

    private LocalDate dataPublicacao;
}
