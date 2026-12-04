package br.edu.ucsal.ms_professor.service;

import br.edu.ucsal.ms_professor.dto.FormacaoAcademicaRequestDTO;
import br.edu.ucsal.ms_professor.dto.FormacaoAcademicaResponseDTO;
import br.edu.ucsal.ms_professor.entity.FormacaoAcademica;
import br.edu.ucsal.ms_professor.entity.Professor;
import br.edu.ucsal.ms_professor.repository.FormacaoAcademicaRepository;
import br.edu.ucsal.ms_professor.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormacaoAcademicaService {

    private final FormacaoAcademicaRepository repository;
    private final ProfessorRepository professorRepository;

    public FormacaoAcademicaService(
            FormacaoAcademicaRepository repository,
            ProfessorRepository professorRepository) {

        this.repository = repository;
        this.professorRepository = professorRepository;
    }

    public FormacaoAcademicaResponseDTO cadastrar(
            FormacaoAcademicaRequestDTO dto) {

        Professor professor = professorRepository.findById(
                        dto.getProfessorId())
                .orElseThrow(() ->
                        new RuntimeException("Professor não encontrado"));

        FormacaoAcademica formacao =
                new FormacaoAcademica();

        formacao.setCategoria(dto.getCategoria());
        formacao.setInstituicao(dto.getInstituicao());
        formacao.setCurso(dto.getCurso());
        formacao.setAnoConclusao(dto.getAnoConclusao());
        formacao.setProfessor(professor);

        FormacaoAcademica salva =
                repository.save(formacao);

        return converterParaDTO(salva);
    }

    public List<FormacaoAcademicaResponseDTO> listar() {

        return repository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public FormacaoAcademicaResponseDTO buscarPorId(Long id) {

        FormacaoAcademica formacao =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Formação não encontrada"));

        return converterParaDTO(formacao);
    }

    private FormacaoAcademicaResponseDTO converterParaDTO(
            FormacaoAcademica formacao) {

        FormacaoAcademicaResponseDTO dto =
                new FormacaoAcademicaResponseDTO();

        dto.setId(formacao.getId());
        dto.setCategoria(formacao.getCategoria());
        dto.setInstituicao(formacao.getInstituicao());
        dto.setCurso(formacao.getCurso());
        dto.setAnoConclusao(formacao.getAnoConclusao());

        if (formacao.getProfessor() != null) {
            dto.setProfessorId(
                    formacao.getProfessor().getId());
        }

        return dto;
    }
}