package es.cic.curso25.proy015.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import es.cic.curso25.proy014.model.Garaje;

public interface GarajeRepository extends JpaRepository<Garaje, Long>{

    public Optional<Garaje> findByLocalizacion(String localizacion);
}
