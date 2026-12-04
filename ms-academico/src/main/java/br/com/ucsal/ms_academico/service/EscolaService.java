package br.com.ucsal.ms_academico.service;

import br.com.ucsal.ms_academico.dto.EscolaRequestDTO;
import br.com.ucsal.ms_academico.entity.Escola;
import br.com.ucsal.ms_academico.entity.Ies;
import br.com.ucsal.ms_academico.repository.EscolaRepository;
import br.com.ucsal.ms_academico.repository.IesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EscolaService {

    private final EscolaRepository repository;
    private final IesRepository iesRepository;

    public Escola salvar(EscolaRequestDTO dto) {
        Escola escola = new Escola();

        escola.setNome(dto.getNome());
        escola.setCoordenador(dto.getCoordenador());

        return salvar(escola, dto.getIesId());
    }

    public Escola salvar(Escola escola, Long iesId){

        Ies ies = iesRepository.findById(iesId)
                .orElseThrow(() ->
                        new RuntimeException("IES nao encontrada"));

        escola.setIes(ies);

        return repository.save(escola);
    }

    public List<Escola> listar(){
        return repository.findAll();
    }

    public Escola buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Escola nao encontrada"));
    }

    public void inativar(Long id){

        Escola escola = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Escola nao encontrada"));

        escola.setAtiva(false);

        repository.save(escola);
    }
}
