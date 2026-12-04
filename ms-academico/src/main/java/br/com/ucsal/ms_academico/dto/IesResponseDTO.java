package br.com.ucsal.ms_academico.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IesResponseDTO {

    private Long id;
    private String nome;
    private String endereco;
    private String telefone;
}