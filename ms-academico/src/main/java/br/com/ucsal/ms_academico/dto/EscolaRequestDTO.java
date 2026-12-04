package br.com.ucsal.ms_academico.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EscolaRequestDTO {

    private String nome;

    private String coordenador;

    private Long iesId;
}
