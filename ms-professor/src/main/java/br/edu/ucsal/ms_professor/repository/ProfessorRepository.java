package br.edu.ucsal.ms_professor.repository;

import br.edu.ucsal.ms_professor.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    boolean existsByEmail(String email);
}