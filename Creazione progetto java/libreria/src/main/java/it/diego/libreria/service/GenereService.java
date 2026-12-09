package it.diego.libreria.service;

import org.springframework.stereotype.Service;

import it.diego.libreria.repository.GenereRepository;

import it.diego.libreria.entity.Genere;
import it.diego.libreria.exception.GenereNonTrovatoException;
import it.diego.libreria.dto.GenereResponseDTO;
import it.diego.libreria.dto.GenereRequestDTO;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

// Gestisce la logica applicativa relativa ai generi.
@Service
public class GenereService {

    // Repository necessario per recuperare i dati dei generi.
    private final GenereRepository genereRepository;

    // Constructor injection: riceve il Repository e inizializza il campo.
    public GenereService(GenereRepository genereRepository) {
        this.genereRepository = genereRepository;
    }

    // Recupera tutti i generi e li converte in DTO.
    public List<GenereResponseDTO> getAllGeneri() {

        // Recupera tutti i generi dal database.
        List<Genere> generi = genereRepository.findAll();

        // Crea una lista che conterrà i DTO.
        List<GenereResponseDTO> generiDTO = new ArrayList<>();

        // Scorre tutti i generi recuperati.
        for (Genere genere : generi) {

            generiDTO.add(new GenereResponseDTO(
                    genere.getId(),
                    genere.getNome()));
        }

        return generiDTO;
    }

    // Recupera un singolo genere tramite il suo ID.
    public GenereResponseDTO getGenereById(Integer id) {

        // Cerca il genere tramite il suo ID.
        Optional<Genere> genere = genereRepository.findById(id);

        // Verifica se il genere è presente.
        if (genere.isPresent()) {

            // Recupera l'oggetto Genere trovato.
            Genere genereTrovato = genere.get();

            // Converte il genere in DTO e lo restituisce.
            return new GenereResponseDTO(
                    genereTrovato.getId(),
                    genereTrovato.getNome());

        } else {

            // Segnala che il genere non è stato trovato.
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }

    // Crea un nuovo genere e lo salva nel database.
    public GenereResponseDTO creaGenere(GenereRequestDTO dto) {

        // Crea una nuova Entity.
        Genere genere = new Genere();

        // Assegna all'Entity il nome ricevuto dal DTO.
        genere.setNome(dto.getNome());

        // Salva il genere nel database.
        Genere genereSalvato = genereRepository.save(genere);

        // Converte l'Entity salvata in ResponseDTO.
        return new GenereResponseDTO(
                genereSalvato.getId(),
                genereSalvato.getNome()
        );
    }

    // Modifica un genere già esistente.
    public GenereResponseDTO aggiornaGenere(Integer id, GenereRequestDTO dto) {

        // Cerca il genere tramite il suo ID.
        Optional<Genere> genere = genereRepository.findById(id);

        // Verifica se il genere è presente.
        if (genere.isPresent()) {

            // Recupera l'Entity trovata.
            Genere genereTrovato = genere.get();

            // Modifica il nome del genere.
            genereTrovato.setNome(dto.getNome());

            // Salva il genere aggiornato nel database.
            Genere genereAggiornato = genereRepository.save(genereTrovato);

            // Converte l'Entity aggiornata in ResponseDTO.
            return new GenereResponseDTO(
                    genereAggiornato.getId(),
                    genereAggiornato.getNome()
            );

        } else {

            // Segnala che il genere non è stato trovato.
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }

    // Elimina un genere esistente.
    public void eliminaGenere(Integer id) {

        // Cerca il genere tramite il suo ID.
        Optional<Genere> genere = genereRepository.findById(id);

        // Verifica se il genere è presente.
        if (genere.isPresent()) {

            // Recupera l'Entity trovata.
            Genere genereTrovato = genere.get();

            // Elimina il genere dal database.
            genereRepository.delete(genereTrovato);

        } else {

            // Segnala che il genere non è stato trovato.
            throw new GenereNonTrovatoException("Genere non trovato");
        }
    }
}