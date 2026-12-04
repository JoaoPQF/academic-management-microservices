package br.com.ucsal.ms_academico.service;

import br.com.ucsal.ms_academico.dto.DisciplinaRequestDTO;
import br.com.ucsal.ms_academico.entity.Disciplina;
import br.com.ucsal.ms_academico.entity.Escola;
import br.com.ucsal.ms_academico.repository.DisciplinaRepository;
import br.com.ucsal.ms_academico.repository.EscolaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository repository;
    private final EscolaRepository escolaRepository;

    public Disciplina salvar(DisciplinaRequestDTO dto) {
        Disciplina disciplina = new Disciplina();

        disciplina.setSigla(dto.getSigla());
        disciplina.setDescricao(dto.getDescricao());
        disciplina.setCargaHoraria(dto.getCargaHoraria());

        return salvar(disciplina, dto.getEscolaId());
    }

    public Disciplina salvar(
            Disciplina disciplina,
            Long escolaId){

        Escola escola = escolaRepository
                .findById(escolaId)
                .orElseThrow(() ->
                        new RuntimeException("Escola nao encontrada"));

        disciplina.setEscola(escola);
        disciplina.setDataCadastro(LocalDate.now());

        return repository.save(disciplina);
    }

    public List<Disciplina> listar(){
        return repository.findAll();
    }

    public Disciplina buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Disciplina nao encontrada"));
    }

    public void inativar(Long id){

        Disciplina disciplina = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Disciplina nao encontrada"));

        disciplina.setAtiva(false);

        repository.save(disciplina);
    }
}
