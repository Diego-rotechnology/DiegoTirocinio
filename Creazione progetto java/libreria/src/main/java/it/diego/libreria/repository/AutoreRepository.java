
package it.diego.libreria.repository;

import it.diego.libreria.entity.Autore;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AutoreRepository extends JpaRepository<Autore, Integer> {

    Optional<Autore> findByNomeIgnoreCaseAndCognomeIgnoreCase(
            String nome,
            String cognome);

}
