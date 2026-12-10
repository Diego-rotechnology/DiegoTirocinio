package it.diego.libreria.service;

import org.springframework.stereotype.Service;

import it.diego.libreria.repository.AutoreRepository;
import it.diego.libreria.entity.Autore;
import it.diego.libreria.dto.AutoreRequestDTO;
import it.diego.libreria.dto.AutoreResponseDTO;
import it.diego.libreria.exception.AutoreNonTrovatoException;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

// Gestisce la logica applicativa relativa agli autori.
@Service
public class AutoreService {

    // Repository necessario per accedere ai dati degli autori.
    private final AutoreRepository autoreRepository;

    // Constructor injection: riceve il Repository e inizializza il campo.
    public AutoreService(AutoreRepository autoreRepository) {
        this.autoreRepository = autoreRepository;
    }

    // Recupera tutti gli autori e li converte in DTO.
    public List<AutoreResponseDTO> getAllAutori() {

        // Recupera tutti gli autori dal database.
        List<Autore> autori = autoreRepository.findAll();

        // Crea una lista che conterrà i DTO.
        List<AutoreResponseDTO> autoriDTO = new ArrayList<>();

        // Scorre tutti gli autori recuperati.
        for (Autore autore : autori) {

            autoriDTO.add(convertiInDTO(autore));
        }

        return autoriDTO;
    }

    // Recupera un singolo autore tramite il suo ID.
    public AutoreResponseDTO getAutoreById(Integer id) {

        // Cerca l'autore tramite il suo ID.
        Optional<Autore> autore = autoreRepository.findById(id);

        // Verifica se l'autore è presente.
        if (autore.isPresent()) {

            // Recupera l'oggetto Autore trovato.
            Autore autoreTrovato = autore.get();

            // Converte l'autore in DTO e lo restituisce.
            return convertiInDTO(autoreTrovato);

        } else {

            // Segnala che l'autore non è stato trovato.
            throw new AutoreNonTrovatoException("Autore non trovato");
        }
    }

    // Crea un autore e restituisce il relativo DTO.
    public AutoreResponseDTO creaAutore(AutoreRequestDTO dto) {

        // Crea e salva l'autore.
        Autore autoreSalvato = creaAutoreEntity(dto);

        // Converte l'Entity salvata in ResponseDTO.
        return convertiInDTO(autoreSalvato);
    }

    // Crea una nuova Entity Autore e la salva nel database.
    public Autore creaAutoreEntity(AutoreRequestDTO dto) {

        // Crea una nuova Entity.
        Autore autore = new Autore();

        // Assegna i dati ricevuti dal DTO.
        autore.setNome(dto.getNome());
        autore.setCognome(dto.getCognome());
        autore.setDataDiNascita(dto.getDataDiNascita());
        autore.setNazionalita(dto.getNazionalita());

        // Salva l'autore nel database.
        return autoreRepository.save(autore);
    }

    // Aggiorna un autore esistente e restituisce il relativo DTO.
    public AutoreResponseDTO aggiornaAutore(Integer id, AutoreRequestDTO dto) {

        // Cerca l'autore tramite il suo ID.
        Optional<Autore> autore = autoreRepository.findById(id);

        // Verifica se l'autore è presente.
        if (autore.isPresent()) {

            // Recupera l'Entity trovata.
            Autore autoreTrovato = autore.get();

            // Aggiorna il nome.
            autoreTrovato.setNome(dto.getNome());

            // Aggiorna il cognome.
            autoreTrovato.setCognome(dto.getCognome());

            // Aggiorna la data di nascita.
            autoreTrovato.setDataDiNascita(dto.getDataDiNascita());

            // Aggiorna la nazionalità.
            autoreTrovato.setNazionalita(dto.getNazionalita());

            // Salva l'autore aggiornato nel database.
            Autore autoreAggiornato = autoreRepository.save(autoreTrovato);

            // Converte l'Entity aggiornata in ResponseDTO.
            return convertiInDTO(autoreAggiornato);

        } else {

            // Segnala che l'autore non è stato trovato.
            throw new AutoreNonTrovatoException("Autore non trovato");
        }
    }

    // Elimina un autore tramite il suo ID.
    public void eliminaAutore(Integer id) {

        // Cerca l'autore tramite il suo ID.
        Optional<Autore> autore = autoreRepository.findById(id);

        // Verifica se l'autore è presente.
        if (autore.isPresent()) {

            // Recupera l'Entity trovata.
            Autore autoreTrovato = autore.get();

            // Elimina l'autore dal database.
            autoreRepository.delete(autoreTrovato);

        } else {

            // Segnala che l'autore non è stato trovato.
            throw new AutoreNonTrovatoException("Autore non trovato");
        }
    }

    // Converte un autore Entity nel corrispondente DTO.
    private AutoreResponseDTO convertiInDTO(Autore autore) {

        return new AutoreResponseDTO(
                autore.getId(),
                autore.getNome(),
                autore.getCognome(),
                autore.getDataDiNascita(),
                autore.getNazionalita()
        );
    }
}