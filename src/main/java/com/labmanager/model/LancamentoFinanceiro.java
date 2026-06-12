package com.labmanager.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class LancamentoFinanceiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descricao;

    private double valor;

    private LocalDate data;

    @Enumerated(EnumType.STRING)
    private TipoLancamento tipo;
}
