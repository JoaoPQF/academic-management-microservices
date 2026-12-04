package br.com.ucsal.ms_disponibilidade.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisponibilidadeRequestDTO {

    private Long professorId;

    private String diaSemana;

    private String horaInicio;

    private String horaFim;
}
