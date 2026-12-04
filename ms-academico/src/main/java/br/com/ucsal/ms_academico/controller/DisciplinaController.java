package br.com.ucsal.ms_academico.controller;

import br.com.ucsal.ms_academico.dto.DisciplinaRequestDTO;
import br.com.ucsal.ms_academico.entity.Disciplina;
import br.com.ucsal.ms_academico.service.DisciplinaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aca/disciplinas")
@RequiredArgsConstructor
public class DisciplinaController {

    private final DisciplinaService service;

    @GetMapping
    public List<Disciplina> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Disciplina buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Disciplina salvar(@RequestBody DisciplinaRequestDTO dto) {
        return service.salvar(dto);
    }

    @PatchMapping("/{id}/inativar")
    public void inativar(@PathVariable Long id) {
        service.inativar(id);
    }
}
