package br.edu.ucsal.ms_professor.controller;

import br.edu.ucsal.ms_professor.dto.ProfessorRequestDTO;
import br.edu.ucsal.ms_professor.dto.ProfessorResponseDTO;
import br.edu.ucsal.ms_professor.entity.Professor;
import br.edu.ucsal.ms_professor.service.ProfessorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/prof/professores", "/api/professores"})
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProfessorResponseDTO> cadastrar(
            @RequestBody ProfessorRequestDTO dto) {

        return ResponseEntity.ok(
                service.cadastrar(dto)
        );
    }

    @GetMapping
    public List<Professor> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Professor buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<String> inativar(
            @PathVariable Long id) {

        service.inativar(id);

        return ResponseEntity.ok(
                "Professor inativado com sucesso"
        );
    }
}
