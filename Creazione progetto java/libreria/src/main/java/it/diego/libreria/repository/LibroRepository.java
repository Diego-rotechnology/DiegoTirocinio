
package it.diego.libreria.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.diego.libreria.entity.Libro;

public interface LibroRepository extends JpaRepository<Libro, Integer> {

    // Verifica se esistono libri associati a un determinato genere.
    boolean existsByGenere_Id(Integer idGenere);

    // Verifica se esistono libri associati a un determinato autore.
    boolean existsByAutori_Id(Integer idAutore);

}
