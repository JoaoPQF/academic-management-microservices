package br.com.ucsal.ms_academico.repository;

import br.com.ucsal.ms_academico.entity.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisciplinaRepository
        extends JpaRepository<Disciplina, Long> {
}
