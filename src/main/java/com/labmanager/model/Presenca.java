package com.labmanager.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Presenca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;

    private boolean presente;

    @Lob
    private String justificativa;

    @ManyToOne
    private Aluno aluno;
}
