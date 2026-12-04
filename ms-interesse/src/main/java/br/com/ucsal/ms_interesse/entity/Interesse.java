package br.com.ucsal.ms_interesse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "interesses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Interesse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long professorId;

    private Long disciplinaId;

    private Integer prioridade;

    private Boolean ativo;
}
