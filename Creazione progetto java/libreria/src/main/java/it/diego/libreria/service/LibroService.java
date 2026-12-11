
package it.diego.libreria.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import it.diego.libreria.repository.LibroRepository;
import it.diego.libreria.repository.GenereRepository;
import it.diego.libreria.repository.AutoreRepository;
import it.diego.libreria.repository.CopiaRepository;

import it.diego.libreria.entity.Libro;
import it.diego.libreria.entity.Genere;
import it.diego.libreria.entity.Autore;

import it.diego.libreria.dto.LibroRequestDTO;
import it.diego.libreria.dto.LibroResponseDTO;
import it.diego.libreria.dto.AutoreRequestDTO;
import it.diego.libreria.dto.AutoreResponseDTO;

import it.diego.libreria.exception.LibroNonTrovatoException;
import it.diego.libreria.exception.GenereNonValidoException;
import it.diego.libreria.exception.AutoreNonTrovatoException;
import it.diego.libreria.exception.LibroConCopieException;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Locale;

// Gestisce la logica applicativa relativa ai libri.
@Service
public class LibroService {

    // Elenco dei generi ammessi e dei rispettivi nomi canonici.
    private static final HashMap<String, String> GENERI_AMMESSI = new HashMap<>();

    static {
        GENERI_AMMESSI.put("fantasy", "Fantasy");
        GENERI_AMMESSI.put("giallo", "Giallo");
        GENERI_AMMESSI.put("romanzo", "Romanzo");
        GENERI_AMMESSI.put("horror", "Horror");
        GENERI_AMMESSI.put("avventura", "Avventura");
        GENERI_AMMESSI.put("fantascienza", "Fantascienza");
        GENERI_AMMESSI.put("storico", "Storico");
        GENERI_AMMESSI.put("biografia", "Biografia");
        GENERI_AMMESSI.put("thriller", "Thriller");
        GENERI_AMMESSI.put("rosa", "Rosa");
        GENERI_AMMESSI.put("commedia", "Commedia");
        GENERI_AMMESSI.put("poesia", "Poesia");
        GENERI_AMMESSI.put("saggio", "Saggio");
        GENERI_AMMESSI.put("fumetto", "Fumetto");
        GENERI_AMMESSI.put("drammatico", "Drammatico");
        GENERI_AMMESSI.put("western", "Western");
    }

    private final LibroRepository libroRepository;
    private final GenereRepository genereRepository;
    private final AutoreRepository autoreRepository;
    private final CopiaRepository copiaRepository;
    private final AutoreService autoreService;

    // Constructor injection.
    public LibroService(
            LibroRepository libroRepository,
            GenereRepository genereRepository,
            AutoreRepository autoreRepository,
            CopiaRepository copiaRepository,
            AutoreService autoreService) {

        this.libroRepository = libroRepository;
        this.genereRepository = genereRepository;
        this.autoreRepository = autoreRepository;
        this.copiaRepository = copiaRepository;
        this.autoreService = autoreService;
    }

    // Recupera tutti i libri e li converte in DTO.
    @Transactional(readOnly = true)
    public List<LibroResponseDTO> getAllLibri() {

        List<Libro> libri = libroRepository.findAll();

        List<LibroResponseDTO> libriDTO = new ArrayList<>();

        for (Libro libro : libri) {
            libriDTO.add(convertiInDTO(libro));
        }

        return libriDTO;
    }

    // Recupera un singolo libro tramite il suo ID.
    @Transactional(readOnly = true)
    public LibroResponseDTO getLibroById(Integer id) {

        Optional<Libro> libro = libroRepository.findById(id);

        if (libro.isPresent()) {
            return convertiInDTO(libro.get());
        } else {
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Crea un nuovo libro insieme al suo genere e ai suoi autori.
    @Transactional
    public LibroResponseDTO creaLibro(LibroRequestDTO libroRequestDTO) {

        // Recupera un genere esistente oppure ne crea uno nuovo.
        Genere genereTrovato = recuperaOCreaGenere(
                libroRequestDTO.getGenere());

        // Recupera gli autori esistenti oppure crea quelli nuovi.
        Set<Autore> autoriTrovati = recuperaOCreaAutori(
                libroRequestDTO.getAutori());

        // Crea un nuovo oggetto Libro.
        Libro libro = new Libro();

        libro.setTitolo(libroRequestDTO.getTitolo());
        libro.setDataPubblicazione(
                libroRequestDTO.getDataPubblicazione());
        libro.setGenere(genereTrovato);
        libro.setAutori(autoriTrovati);

        // Salva il libro e i collegamenti con gli autori.
        Libro libroSalvato = libroRepository.save(libro);

        return convertiInDTO(libroSalvato);
    }

    // Aggiorna un libro esistente e restituisce il relativo DTO.
    @Transactional
    public LibroResponseDTO aggiornaLibro(
            Integer id,
            LibroRequestDTO libroRequestDTO) {

        Optional<Libro> libro = libroRepository.findById(id);

        if (libro.isPresent()) {

            Libro libroTrovato = libro.get();

            // Recupera un genere esistente oppure ne crea uno nuovo.
            Genere genereTrovato = recuperaOCreaGenere(
                    libroRequestDTO.getGenere());

            // Recupera gli autori da associare al libro.
            Set<Autore> autoriTrovati = recuperaOCreaAutori(
                    libroRequestDTO.getAutori());

            libroTrovato.setTitolo(libroRequestDTO.getTitolo());
            libroTrovato.setDataPubblicazione(
                    libroRequestDTO.getDataPubblicazione());
            libroTrovato.setGenere(genereTrovato);
            libroTrovato.setAutori(autoriTrovati);

            Libro libroAggiornato = libroRepository.save(libroTrovato);

            return convertiInDTO(libroAggiornato);

        } else {
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Elimina un libro solo se non possiede copie associate.
    @Transactional
    public void eliminaLibro(Integer id) {

        Optional<Libro> libro = libroRepository.findById(id);

        if (libro.isPresent()) {

            Libro libroTrovato = libro.get();

            // Verifica se esistono copie associate al libro.
            if (copiaRepository.existsByLibro_Id(id)) {

                throw new LibroConCopieException(
                        "Impossibile eliminare il libro: sono presenti copie associate");
            }

            // Se non ci sono copie associate, elimina il libro.
            libroRepository.delete(libroTrovato);

        } else {
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Verifica il genere ammesso e lo recupera oppure lo crea.
    private Genere recuperaOCreaGenere(String nomeGenere) {

        if (nomeGenere == null || nomeGenere.isBlank()) {
            throw new GenereNonValidoException("Genere non valido");
        }

        String chiave = nomeGenere.trim().toLowerCase(Locale.ROOT);

        String nomeCanonico = GENERI_AMMESSI.get(chiave);

        if (nomeCanonico == null) {
            throw new GenereNonValidoException("Genere non valido");
        }

        Optional<Genere> genere = genereRepository.findByNome(nomeCanonico);

        if (genere.isPresent()) {
            return genere.get();
        }

        // Se il genere non esiste, lo crea e lo salva.
        Genere nuovoGenere = new Genere();
        nuovoGenere.setNome(nomeCanonico);

        return genereRepository.save(nuovoGenere);
    }

    // Recupera o crea tutti gli autori ricevuti nella richiesta.
    private Set<Autore> recuperaOCreaAutori(
            List<AutoreRequestDTO> autoriDTO) {

        Set<Autore> autori = new HashSet<>();

        if (autoriDTO == null) {
            return autori;
        }

        for (AutoreRequestDTO autoreDTO : autoriDTO) {

            if (autoreDTO == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Dati autore mancanti");
            }

            Autore autore = recuperaOCreaAutore(autoreDTO);

            autori.add(autore);
        }

        return autori;
    }

    // Recupera un autore esistente oppure ne crea uno nuovo.
    private Autore recuperaOCreaAutore(AutoreRequestDTO autoreDTO) {

        // Se l'ID è presente, recupera l'autore tramite ID.
        if (autoreDTO.getId() != null) {

            return autoreRepository.findById(autoreDTO.getId())
                    .orElseThrow(() ->
                            new AutoreNonTrovatoException(
                                    "Autore non trovato"));
        }

        // Se l'ID è null, nome e cognome sono necessari.
        if (autoreDTO.getNome() == null
                || autoreDTO.getNome().isBlank()
                || autoreDTO.getCognome() == null
                || autoreDTO.getCognome().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome e cognome dell'autore sono obbligatori");
        }

        // Cerca un autore ignorando maiuscole e minuscole.
        Optional<Autore> autoreEsistente =
                autoreRepository.findByNomeIgnoreCaseAndCognomeIgnoreCase(
                        autoreDTO.getNome().trim(),
                        autoreDTO.getCognome().trim());

        if (autoreEsistente.isPresent()) {
            return autoreEsistente.get();
        }

        // Se non esiste, richiama il servizio Autore.
        return autoreService.creaAutoreEntity(autoreDTO);
    }

    // Converte un libro Entity nel corrispondente DTO.
    private LibroResponseDTO convertiInDTO(Libro libro) {

        // Crea una lista per contenere gli autori convertiti in DTO.
        List<AutoreResponseDTO> autoriDTO = new ArrayList<>();

        // Recupera gli autori associati al libro.
        for (Autore autore : libro.getAutori()) {

            // Converte ogni autore Entity in AutoreResponseDTO.
            autoriDTO.add(new AutoreResponseDTO(
                    autore.getId(),
                    autore.getNome(),
                    autore.getCognome(),
                    autore.getDataDiNascita(),
                    autore.getNazionalita()));
        }

        // Restituisce il libro con il genere e la lista degli autori.
        return new LibroResponseDTO(
                libro.getId(),
                libro.getTitolo(),
                libro.getDataPubblicazione(),
                libro.getGenere().getNome(),
                autoriDTO);
    }
}
