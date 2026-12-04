package br.com.ucsal.ms_academico.repository;

import br.com.ucsal.ms_academico.entity.Ies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IesRepository
        extends JpaRepository<Ies, Long> {
}
