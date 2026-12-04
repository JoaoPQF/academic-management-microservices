package br.com.ucsal.ms_academico.service;

import br.com.ucsal.ms_academico.dto.IesRequestDTO;
import br.com.ucsal.ms_academico.dto.IesResponseDTO;
import br.com.ucsal.ms_academico.entity.Ies;

import br.com.ucsal.ms_academico.dto.IesRequestDTO;
import br.com.ucsal.ms_academico.repository.IesRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class IesService {

    private final IesRepository repository;

    public IesResponseDTO cadastrar(IesRequestDTO dto) {

        Ies ies = new Ies();

        ies.setNome(dto.getNome());
        ies.setEndereco(dto.getEndereco());
        ies.setTelefone(dto.getTelefone());

        ies = repository.save(ies);

        return new IesResponseDTO(
                ies.getId(),
                ies.getNome(),
                ies.getEndereco(),
                ies.getTelefone()
        );
    }

    public List<Ies> listar() {
        return repository.findAll();
    }

    public Ies buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("IES não encontrada"));
    }
}
