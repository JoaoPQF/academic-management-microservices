package br.com.ucsal.ms_academico.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class DisciplinaResponseDTO {

    private Long id;

    private String sigla;

    private String descricao;

    private Integer cargaHoraria;

    private LocalDate dataCadastro;

    private Boolean ativa;

    private Long escolaId;
}