package br.edu.ucsal.ms_professor.dto;

public record AuthResponseDTO(
        Long id,
        String email,
        String role,
        String token
) {
}
