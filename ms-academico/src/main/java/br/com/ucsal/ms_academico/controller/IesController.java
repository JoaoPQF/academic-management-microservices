package br.com.ucsal.ms_academico.controller;

import br.com.ucsal.ms_academico.dto.IesRequestDTO;
import br.com.ucsal.ms_academico.dto.IesResponseDTO;
import br.com.ucsal.ms_academico.entity.Ies;
import br.com.ucsal.ms_academico.service.IesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aca/ies")
@RequiredArgsConstructor
public class IesController {

    private final IesService service;

    @PostMapping
    public IesResponseDTO cadastrar(
            @RequestBody IesRequestDTO dto) {

        return service.cadastrar(dto);
    }

    @GetMapping
    public List<Ies> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ies buscarPorId(
            @PathVariable Long id) {

        return service.buscarPorId(id);
    }
}