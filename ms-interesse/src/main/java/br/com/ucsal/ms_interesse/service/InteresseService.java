package br.com.ucsal.ms_interesse.service;

import br.com.ucsal.ms_interesse.dto.InteresseRequestDTO;
import br.com.ucsal.ms_interesse.entity.Interesse;
import br.com.ucsal.ms_interesse.repository.InteresseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InteresseService {

    private final InteresseRepository repository;

    public Interesse salvar(
            InteresseRequestDTO dto) {

        Interesse interesse =
                new Interesse();

        interesse.setProfessorId(dto.getProfessorId());
        interesse.setDisciplinaId(dto.getDisciplinaId());
        interesse.setPrioridade(dto.getPrioridade());
        interesse.setAtivo(true);

        return repository.save(interesse);
    }

    public List<Interesse> listar() {
        return repository.findAll();
    }

    public Interesse buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Interesse não encontrado"));
    }

    public Interesse atualizarPrioridade(
            Long id,
            Integer prioridade) {

        Interesse interesse =
                buscarPorId(id);

        interesse.setPrioridade(prioridade);

        return repository.save(interesse);
    }
}
