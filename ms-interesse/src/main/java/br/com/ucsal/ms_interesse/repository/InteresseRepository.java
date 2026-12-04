package br.com.ucsal.ms_interesse.repository;

import br.com.ucsal.ms_interesse.entity.Interesse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InteresseRepository
        extends JpaRepository<Interesse, Long> {
}
