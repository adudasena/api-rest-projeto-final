package com.api.projeto_final.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer ano;
}
