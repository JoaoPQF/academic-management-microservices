package br.com.ucsal.ms_academico.entity;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Entity
@Table(name = "ies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String endereco;

    private String telefone;


}
