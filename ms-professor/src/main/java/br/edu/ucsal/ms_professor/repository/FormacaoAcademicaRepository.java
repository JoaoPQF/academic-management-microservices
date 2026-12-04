package br.edu.ucsal.ms_professor.repository;

import br.edu.ucsal.ms_professor.entity.FormacaoAcademica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FormacaoAcademicaRepository extends JpaRepository<FormacaoAcademica, Long> {

    List<FormacaoAcademica> findByProfessorId(Long professorId);
}