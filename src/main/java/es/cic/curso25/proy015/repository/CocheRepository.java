package es.cic.curso25.proy015.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.cic.curso25.proy015.model.Coche;

public interface CocheRepository extends JpaRepository<Coche, Long>{

    public Optional<Coche> findByPlaza(int plaza);

}
