package br.com.ucsal.ms_interesse.controller;

import br.com.ucsal.ms_interesse.dto.InteresseRequestDTO;
import br.com.ucsal.ms_interesse.entity.Interesse;
import br.com.ucsal.ms_interesse.service.InteresseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/int/interesses")
@RequiredArgsConstructor
public class InteresseController {

    private final InteresseService service;

    @PostMapping
    public Interesse cadastrar(
            @RequestBody InteresseRequestDTO dto) {

        return service.salvar(dto);
    }

    @GetMapping
    public List<Interesse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Interesse buscar(
            @PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PutMapping({"/{id}/prioridade", "/{id}/prioridade/"})
    public Interesse atualizarPrioridade(
            @PathVariable Long id,
            @RequestParam Integer prioridade) {

        return service.atualizarPrioridade(
                id,
                prioridade);
    }
}
