package it.diego.libreria.service;

import org.springframework.stereotype.Service;

import it.diego.libreria.repository.LibroRepository;
import it.diego.libreria.repository.GenereRepository;

import it.diego.libreria.entity.Libro;
import it.diego.libreria.entity.Genere;

import it.diego.libreria.dto.LibroRequestDTO;
import it.diego.libreria.dto.LibroResponseDTO;

import it.diego.libreria.exception.LibroNonTrovatoException;
import it.diego.libreria.exception.GenereNonTrovatoException;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

// Gestisce la logica applicativa relativa ai libri.
@Service
public class LibroService {

    // Repository necessario per recuperare i dati dei libri.
    private final LibroRepository libroRepository;

    // Repository necessario per recuperare i generi.
    private final GenereRepository genereRepository;

    // Constructor injection: riceve i Repository e inizializza i campi.
    public LibroService(
            LibroRepository libroRepository,
            GenereRepository genereRepository) {

        this.libroRepository = libroRepository;
        this.genereRepository = genereRepository;
    }

    // Recupera tutti i libri e li converte in DTO.
    public List<LibroResponseDTO> getAllLibri() {

        List<Libro> libri = libroRepository.findAll();

        List<LibroResponseDTO> libriDTO = new ArrayList<>();

        for (Libro libro : libri) {
            libriDTO.add(convertiInDTO(libro));
        }

        return libriDTO;
    }

    // Recupera un singolo libro tramite il suo ID e lo converte in DTO.
    public LibroResponseDTO getLibroById(Integer id) {

        Optional<Libro> libro = libroRepository.findById(id);

        if (libro.isPresent()) {
            return convertiInDTO(libro.get());
        } else {
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Crea un nuovo libro e restituisce il relativo DTO.
    public LibroResponseDTO creaLibro(LibroRequestDTO libroRequestDTO) {

        // Cerca il genere tramite il suo ID.
        Optional<Genere> genere = genereRepository.findById(
                libroRequestDTO.getIdGenere());

        // Verifica se il genere è presente nel database.
        if (genere.isPresent()) {

            // Recupera l'oggetto Genere trovato.
            Genere genereTrovato = genere.get();

            // Crea un nuovo oggetto Libro.
            Libro libro = new Libro();

            // Imposta il titolo del libro.
            libro.setTitolo(libroRequestDTO.getTitolo());

            // Imposta la data di pubblicazione.
            libro.setDataPubblicazione(libroRequestDTO.getDataPubblicazione());

            // Imposta il genere del libro.
            libro.setGenere(genereTrovato);

            // Salva il nuovo libro nel database.
            Libro libroSalvato = libroRepository.save(libro);

            // Converte il libro salvato in DTO e lo restituisce.
            return convertiInDTO(libroSalvato);

        } else {

            // Segnala che il genere non è stato trovato.
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }

    // Aggiorna un libro esistente e restituisce il relativo DTO.
    public LibroResponseDTO aggiornaLibro(Integer id, LibroRequestDTO libroRequestDTO) {

        // Cerca il libro tramite il suo ID.
        Optional<Libro> libro = libroRepository.findById(id);

        // Verifica se il libro è presente nel database.
        if (libro.isPresent()) {

            // Recupera l'oggetto Libro trovato.
            Libro libroTrovato = libro.get();

            // Cerca il nuovo genere tramite il suo ID.
            Optional<Genere> genere = genereRepository.findById(
                    libroRequestDTO.getIdGenere());

            // Verifica se il genere è presente nel database.
            if (genere.isPresent()) {

                // Recupera il nuovo oggetto Genere.
                Genere genereTrovato = genere.get();

                // Aggiorna il titolo del libro.
                libroTrovato.setTitolo(libroRequestDTO.getTitolo());

                // Aggiorna la data di pubblicazione.
                libroTrovato.setDataPubblicazione(libroRequestDTO.getDataPubblicazione());

                // Aggiorna il genere del libro.
                libroTrovato.setGenere(genereTrovato);

                // Salva il libro aggiornato nel database.
                Libro libroAggiornato = libroRepository.save(libroTrovato);

                // Converte il libro aggiornato in DTO e lo restituisce.
                return convertiInDTO(libroAggiornato);

            } else {

                // Segnala che il genere non è stato trovato.
                throw new GenereNonTrovatoException("Genere non trovato");
            }

        } else {

            // Segnala che il libro non è stato trovato.
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Elimina un libro tramite il suo ID.
    public void eliminaLibro(Integer id) {

        // Cerca il libro tramite il suo ID.
        Optional<Libro> libro = libroRepository.findById(id);

        // Verifica se il libro è presente nel database.
        if (libro.isPresent()) {

            // Recupera l'oggetto Libro trovato.
            Libro libroTrovato = libro.get();

            // Elimina il libro dal database.
            libroRepository.delete(libroTrovato);

        } else {

            // Segnala che il libro non è stato trovato.
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Converte un libro Entity nel corrispondente DTO.
    private LibroResponseDTO convertiInDTO(Libro libro) {

        return new LibroResponseDTO(
                libro.getId(),
                libro.getTitolo(),
                libro.getDataPubblicazione(),
                libro.getGenere().getNome());
    }
}