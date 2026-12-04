package br.com.ucsal.ms_disponibilidade.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "disponibilidades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Disponibilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long professorId;

    private String diaSemana;

    private String horaInicio;

    private String horaFim;

    private Boolean ativo;
}