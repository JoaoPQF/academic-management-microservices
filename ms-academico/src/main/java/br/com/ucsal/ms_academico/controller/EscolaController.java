package br.com.ucsal.ms_academico.controller;

import br.com.ucsal.ms_academico.dto.EscolaRequestDTO;
import br.com.ucsal.ms_academico.entity.Escola;
import br.com.ucsal.ms_academico.service.EscolaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aca/escolas")
@RequiredArgsConstructor
public class EscolaController {

    private final EscolaService service;

    @GetMapping
    public List<Escola> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Escola buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Escola salvar(@RequestBody EscolaRequestDTO dto) {
        return service.salvar(dto);
    }

    @PatchMapping("/{id}/inativar")
    public void inativar(@PathVariable Long id) {
        service.inativar(id);
    }
}

