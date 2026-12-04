package br.com.ucsal.ms_disponibilidade.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DisponibilidadeResponseDTO {

    private Long id;

    private Long professorId;

    private String diaSemana;

    private String horaInicio;

    private String horaFim;

    private Boolean ativo;
}
