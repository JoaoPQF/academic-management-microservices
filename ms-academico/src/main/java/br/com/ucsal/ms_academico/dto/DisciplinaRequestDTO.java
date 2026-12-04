package br.com.ucsal.ms_academico.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisciplinaRequestDTO {

    private String sigla;

    private String descricao;

    private Integer cargaHoraria;

    private Long escolaId;
}