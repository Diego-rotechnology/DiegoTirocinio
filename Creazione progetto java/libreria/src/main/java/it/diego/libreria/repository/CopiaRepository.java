
package it.diego.libreria.repository;

import it.diego.libreria.entity.Copia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CopiaRepository extends JpaRepository<Copia, Integer> {

    // Verifica se esistono copie associate a un determinato libro.
    boolean existsByLibro_Id(Integer idLibro);

}
