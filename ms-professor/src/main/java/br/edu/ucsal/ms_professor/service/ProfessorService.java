package br.edu.ucsal.ms_professor.service;

import br.edu.ucsal.ms_professor.dto.ProfessorRequestDTO;
import br.edu.ucsal.ms_professor.dto.ProfessorResponseDTO;
import br.edu.ucsal.ms_professor.entity.Professor;
import br.edu.ucsal.ms_professor.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public ProfessorResponseDTO cadastrar(ProfessorRequestDTO dto) {

        if(repository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Email já cadastrado");
        }

        Professor professor = new Professor();

        professor.setMatricula(dto.getMatricula());
        professor.setNomeCompleto(dto.getNomeCompleto());
        professor.setEmail(dto.getEmail());
        professor.setTelefone(dto.getTelefone());
        professor.setAtivo(true);

        Professor salvo = repository.save(professor);

        return converterParaDTO(salvo);
    }

    public List<Professor> listar() {
        return repository.findAll();
    }

    public Professor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));
    }

    public void inativar(Long id) {

        Professor professor = buscarPorId(id);

        professor.setAtivo(false);

        repository.save(professor);
    }

    private ProfessorResponseDTO converterParaDTO(
            Professor professor) {

        ProfessorResponseDTO dto =
                new ProfessorResponseDTO();

        dto.setId(professor.getId());
        dto.setMatricula(professor.getMatricula());
        dto.setNomeCompleto(professor.getNomeCompleto());
        dto.setEmail(professor.getEmail());
        dto.setAtivo(professor.getAtivo());

        return dto;
    }

}