package br.com.ucsal.ms_disponibilidade.service;

import br.com.ucsal.ms_disponibilidade.dto.DisponibilidadeRequestDTO;
import br.com.ucsal.ms_disponibilidade.dto.DisponibilidadeResponseDTO;
import br.com.ucsal.ms_disponibilidade.entity.Disponibilidade;
import br.com.ucsal.ms_disponibilidade.repository.DisponibilidadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisponibilidadeService {

    private final DisponibilidadeRepository repository;

    public DisponibilidadeResponseDTO cadastrar(
            DisponibilidadeRequestDTO dto){

        Disponibilidade disponibilidade =
                new Disponibilidade();

        disponibilidade.setProfessorId(
                dto.getProfessorId());

        disponibilidade.setDiaSemana(
                dto.getDiaSemana());

        disponibilidade.setHoraInicio(
                dto.getHoraInicio());

        disponibilidade.setHoraFim(
                dto.getHoraFim());

        disponibilidade.setAtivo(true);

        disponibilidade = repository.save(disponibilidade);

        return toResponse(disponibilidade);
    }

    public List<DisponibilidadeResponseDTO> listarTodos(){

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DisponibilidadeResponseDTO buscarPorId(
            Long id){

        Disponibilidade disponibilidade =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Disponibilidade não encontrada"));

        return toResponse(disponibilidade);
    }

    public List<DisponibilidadeResponseDTO> listarPorProfessor(
            Long professorId){

        return repository.findByProfessorId(professorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public DisponibilidadeResponseDTO atualizar(
            Long id,
            DisponibilidadeRequestDTO dto){

        Disponibilidade disponibilidade =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Disponibilidade não encontrada"));

        disponibilidade.setProfessorId(
                dto.getProfessorId());

        disponibilidade.setDiaSemana(
                dto.getDiaSemana());

        disponibilidade.setHoraInicio(
                dto.getHoraInicio());

        disponibilidade.setHoraFim(
                dto.getHoraFim());

        disponibilidade = repository.save(disponibilidade);

        return toResponse(disponibilidade);
    }

    public void excluir(Long id){

        Disponibilidade disponibilidade =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Disponibilidade não encontrada"));

        repository.delete(disponibilidade);
    }

    private DisponibilidadeResponseDTO toResponse(
            Disponibilidade disponibilidade){

        return new DisponibilidadeResponseDTO(
                disponibilidade.getId(),
                disponibilidade.getProfessorId(),
                disponibilidade.getDiaSemana(),
                disponibilidade.getHoraInicio(),
                disponibilidade.getHoraFim(),
                disponibilidade.getAtivo()
        );
    }
}