
package it.diego.libreria.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.diego.libreria.repository.GenereRepository;
import it.diego.libreria.repository.LibroRepository;

import it.diego.libreria.entity.Genere;

import it.diego.libreria.exception.GenereNonTrovatoException;
import it.diego.libreria.exception.GenereInUsoException;

import it.diego.libreria.dto.GenereResponseDTO;
import it.diego.libreria.dto.GenereRequestDTO;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

// Gestisce la logica applicativa relativa ai generi.
@Service
public class GenereService {

    // Repository necessario per recuperare i generi.
    private final GenereRepository genereRepository;

    // Repository necessario per verificare i libri associati.
    private final LibroRepository libroRepository;

    // Constructor injection.
    public GenereService(
            GenereRepository genereRepository,
            LibroRepository libroRepository) {

        this.genereRepository = genereRepository;
        this.libroRepository = libroRepository;
    }

    // Recupera tutti i generi e li converte in DTO.
    public List<GenereResponseDTO> getAllGeneri() {

        List<Genere> generi = genereRepository.findAll();

        List<GenereResponseDTO> generiDTO = new ArrayList<>();

        for (Genere genere : generi) {

            generiDTO.add(new GenereResponseDTO(
                    genere.getId(),
                    genere.getNome()));
        }

        return generiDTO;
    }

    // Recupera un singolo genere tramite il suo ID.
    public GenereResponseDTO getGenereById(Integer id) {

        Optional<Genere> genere = genereRepository.findById(id);

        if (genere.isPresent()) {

            Genere genereTrovato = genere.get();

            return new GenereResponseDTO(
                    genereTrovato.getId(),
                    genereTrovato.getNome());

        } else {
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }

    // Crea un nuovo genere.
    public GenereResponseDTO creaGenere(GenereRequestDTO dto) {

        Genere genere = new Genere();

        genere.setNome(dto.getNome());

        Genere genereSalvato = genereRepository.save(genere);

        return new GenereResponseDTO(
                genereSalvato.getId(),
                genereSalvato.getNome()
        );
    }

    // Modifica un genere già esistente.
    public GenereResponseDTO aggiornaGenere(Integer id, GenereRequestDTO dto) {

        Optional<Genere> genere = genereRepository.findById(id);

        if (genere.isPresent()) {

            Genere genereTrovato = genere.get();

            genereTrovato.setNome(dto.getNome());

            Genere genereAggiornato = genereRepository.save(genereTrovato);

            return new GenereResponseDTO(
                    genereAggiornato.getId(),
                    genereAggiornato.getNome()
            );

        } else {
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }

    // Elimina un genere solo se non è utilizzato da nessun libro.
    @Transactional
    public void eliminaGenere(Integer id) {

        Optional<Genere> genere = genereRepository.findById(id);

        if (genere.isPresent()) {

            Genere genereTrovato = genere.get();

            // Verifica se esistono libri associati al genere.
            if (libroRepository.existsByGenere_Id(id)) {

                throw new GenereInUsoException(
                        "Impossibile eliminare il genere: è utilizzato da uno o più libri");
            }

            // Se non ci sono libri associati, elimina il genere.
            genereRepository.delete(genereTrovato);

        } else {
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }
}
