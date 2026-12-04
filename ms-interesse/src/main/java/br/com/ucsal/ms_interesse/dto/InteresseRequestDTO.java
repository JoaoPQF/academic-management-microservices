package br.com.ucsal.ms_interesse.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InteresseRequestDTO {

    private Long professorId;

    private Long disciplinaId;

    private Integer prioridade;
}