package br.com.ucsal.ms_academico.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "disciplinas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sigla;

    private String descricao;

    private Integer cargaHoraria;

    private LocalDate dataCadastro;

    private Boolean ativa = true;

    @ManyToOne
    @JoinColumn(name = "escola_id")
    private Escola escola;
}