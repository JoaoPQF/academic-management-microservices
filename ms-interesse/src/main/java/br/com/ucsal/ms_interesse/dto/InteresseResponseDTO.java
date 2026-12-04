package br.com.ucsal.ms_interesse.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class InteresseResponseDTO {

    private Long id;

    private Long professorId;

    private Long disciplinaId;

    private Integer prioridade;

    private Boolean ativo;
}