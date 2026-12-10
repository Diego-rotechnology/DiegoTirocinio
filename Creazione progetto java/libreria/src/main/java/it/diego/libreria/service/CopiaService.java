package it.diego.libreria.service;

import org.springframework.stereotype.Service;

import it.diego.libreria.repository.CopiaRepository;
import it.diego.libreria.repository.LibroRepository;

import it.diego.libreria.entity.Copia;
import it.diego.libreria.entity.Libro;

import it.diego.libreria.dto.CopiaRequestDTO;
import it.diego.libreria.dto.CopiaResponseDTO;

import it.diego.libreria.exception.CopiaNonTrovataException;
import it.diego.libreria.exception.LibroNonTrovatoException;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

// Gestisce la logica applicativa relativa alle copie.
@Service
public class CopiaService {

    private final CopiaRepository copiaRepository;
    private final LibroRepository libroRepository;

    // Constructor injection.
    public CopiaService(
            CopiaRepository copiaRepository,
            LibroRepository libroRepository) {

        this.copiaRepository = copiaRepository;
        this.libroRepository = libroRepository;
    }

    // Recupera tutte le copie e le converte in DTO.
    public List<CopiaResponseDTO> getAllCopie() {

        // Recupera tutte le copie dal database.
        List<Copia> copie = copiaRepository.findAll();

        // Crea una lista che conterrà i DTO.
        List<CopiaResponseDTO> copieDTO = new ArrayList<>();

        // Scorre tutte le copie recuperate.
        for (Copia copia : copie) {

            copieDTO.add(new CopiaResponseDTO(
                    copia.getId(),
                    copia.getLibro().getId(),
                    copia.getCasaEditrice(),
                    copia.getNumeroCopie()
            ));
        }

        return copieDTO;
    }

    // Recupera una singola copia tramite il suo ID.
    public CopiaResponseDTO getCopiaById(Integer id) {

        // Cerca la copia tramite il suo ID.
        Optional<Copia> copia = copiaRepository.findById(id);

        // Verifica se la copia è presente.
        if (copia.isPresent()) {

            // Recupera l'Entity trovata.
            Copia copiaTrovata = copia.get();

            // Converte la copia in DTO e la restituisce.
            return new CopiaResponseDTO(
                    copiaTrovata.getId(),
                    copiaTrovata.getLibro().getId(),
                    copiaTrovata.getCasaEditrice(),
                    copiaTrovata.getNumeroCopie()
            );

        } else {

            // Segnala che la copia non è stata trovata.
            throw new CopiaNonTrovataException("Copia non trovata");
        }
    }

    // Crea una nuova copia e restituisce il relativo DTO.
    public CopiaResponseDTO creaCopia(CopiaRequestDTO dto) {

        // Cerca il libro tramite il suo ID.
        Optional<Libro> libro = libroRepository.findById(dto.getIdLibro());

        // Verifica se il libro è presente.
        if (libro.isPresent()) {

            // Recupera l'Entity Libro trovata.
            Libro libroTrovato = libro.get();

            // Crea una nuova Entity Copia.
            Copia copia = new Copia();

            // Associa il libro alla copia.
            copia.setLibro(libroTrovato);

            // Assegna la casa editrice.
            copia.setCasaEditrice(dto.getCasaEditrice());

            // Assegna il numero di copie.
            copia.setNumeroCopie(dto.getNumeroCopie());

            // Salva la copia nel database.
            Copia copiaSalvata = copiaRepository.save(copia);

            // Converte la copia salvata in ResponseDTO.
            return new CopiaResponseDTO(
                    copiaSalvata.getId(),
                    copiaSalvata.getLibro().getId(),
                    copiaSalvata.getCasaEditrice(),
                    copiaSalvata.getNumeroCopie()
            );

        } else {

            // Segnala che il libro non è stato trovato.
            throw new LibroNonTrovatoException("Libro non trovato");
        }
    }

    // Aggiorna una copia esistente e restituisce il relativo DTO.
    public CopiaResponseDTO aggiornaCopia(Integer id, CopiaRequestDTO dto) {

        // Cerca la copia tramite il suo ID.
        Optional<Copia> copia = copiaRepository.findById(id);

        // Verifica se la copia è presente.
        if (copia.isPresent()) {

            // Recupera l'Entity trovata.
            Copia copiaTrovata = copia.get();

            // Cerca il libro tramite il suo ID.
            Optional<Libro> libro = libroRepository.findById(dto.getIdLibro());

            // Verifica se il libro è presente.
            if (libro.isPresent()) {

                // Recupera l'Entity Libro trovata.
                Libro libroTrovato = libro.get();

                // Aggiorna il libro associato alla copia.
                copiaTrovata.setLibro(libroTrovato);

                // Aggiorna la casa editrice.
                copiaTrovata.setCasaEditrice(dto.getCasaEditrice());

                // Aggiorna il numero delle copie.
                copiaTrovata.setNumeroCopie(dto.getNumeroCopie());

                // Salva la copia aggiornata nel database.
                Copia copiaAggiornata = copiaRepository.save(copiaTrovata);

                // Converte la copia aggiornata in ResponseDTO.
                return new CopiaResponseDTO(
                        copiaAggiornata.getId(),
                        copiaAggiornata.getLibro().getId(),
                        copiaAggiornata.getCasaEditrice(),
                        copiaAggiornata.getNumeroCopie()
                );

            } else {

                // Segnala che il libro non è stato trovato.
                throw new LibroNonTrovatoException("Libro non trovato");
            }

        } else {

            // Segnala che la copia non è stata trovata.
            throw new CopiaNonTrovataException("Copia non trovata");
        }
    }

    // Elimina una copia tramite il suo ID.
    public void eliminaCopia(Integer id) {

        // Cerca la copia tramite il suo ID.
        Optional<Copia> copia = copiaRepository.findById(id);

        // Verifica se la copia è presente.
        if (copia.isPresent()) {

            // Recupera l'Entity trovata.
            Copia copiaTrovata = copia.get();

            // Elimina la copia dal database.
            copiaRepository.delete(copiaTrovata);

        } else {

            // Segnala che la copia non è stata trovata.
            throw new CopiaNonTrovataException("Copia non trovata");
        }
    }
}