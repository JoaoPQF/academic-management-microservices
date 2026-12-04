package br.com.ucsal.ms_disponibilidade.controller;

import br.com.ucsal.ms_disponibilidade.dto.DisponibilidadeRequestDTO;
import br.com.ucsal.ms_disponibilidade.dto.DisponibilidadeResponseDTO;
import br.com.ucsal.ms_disponibilidade.service.DisponibilidadeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/-6" +
        "disponibilidades")
@RequiredArgsConstructor
public class DisponibilidadeController {

    private final DisponibilidadeService service;

    @PostMapping
    public DisponibilidadeResponseDTO cadastrar(
            @RequestBody DisponibilidadeRequestDTO dto){

        return service.cadastrar(dto);
    }

    @GetMapping
    public List<DisponibilidadeResponseDTO> listarTodos(){

        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public DisponibilidadeResponseDTO buscarPorId(
            @PathVariable Long id){

        return service.buscarPorId(id);
    }

    @GetMapping("/professor/{professorId}")
    public List<DisponibilidadeResponseDTO> listarProfessor(
            @PathVariable Long professorId){

        return service.listarPorProfessor(professorId);
    }

    @PutMapping("/{id}")
    public DisponibilidadeResponseDTO atualizar(
            @PathVariable Long id,
            @RequestBody DisponibilidadeRequestDTO dto){

        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id){

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
