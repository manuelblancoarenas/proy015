package es.cic.curso25.proy015.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.cic.curso25.proy015.model.Multa;

public interface MultaRepository extends JpaRepository<Multa, Long>{

    public Optional<Multa> findMultaByReferencia(String referencia);
}
