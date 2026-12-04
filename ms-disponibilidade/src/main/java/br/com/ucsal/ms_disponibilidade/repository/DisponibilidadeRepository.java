package br.com.ucsal.ms_disponibilidade.repository;

import br.com.ucsal.ms_disponibilidade.entity.Disponibilidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisponibilidadeRepository
        extends JpaRepository<Disponibilidade, Long> {

    List<Disponibilidade> findByProfessorId(Long professorId);
}