package br.com.ucsal.ms_academico.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EscolaResponseDTO {

    private Long id;

    private String nome;

    private String coordenador;

    private Boolean ativa;

    private Long iesId;
}