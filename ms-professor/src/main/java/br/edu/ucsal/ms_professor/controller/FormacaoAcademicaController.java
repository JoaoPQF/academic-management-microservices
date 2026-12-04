package br.edu.ucsal.ms_professor.controller;

import br.edu.ucsal.ms_professor.dto.FormacaoAcademicaRequestDTO;
import br.edu.ucsal.ms_professor.dto.FormacaoAcademicaResponseDTO;
import br.edu.ucsal.ms_professor.service.FormacaoAcademicaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prof/formacoes")
public class FormacaoAcademicaController {

    private final FormacaoAcademicaService service;

    public FormacaoAcademicaController(
            FormacaoAcademicaService service) {

        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FormacaoAcademicaResponseDTO>
    cadastrar(
            @RequestBody FormacaoAcademicaRequestDTO dto) {

        return ResponseEntity.ok(
                service.cadastrar(dto));
    }

    @GetMapping
    public List<FormacaoAcademicaResponseDTO> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public FormacaoAcademicaResponseDTO buscar(
            @PathVariable Long id) {

        return service.buscarPorId(id);
    }
}