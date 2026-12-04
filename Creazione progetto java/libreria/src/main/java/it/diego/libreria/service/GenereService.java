package it.diego.libreria.service;

import org.springframework.stereotype.Service;

import it.diego.libreria.repository.GenereRepository;

import it.diego.libreria.entity.Genere;
import it.diego.libreria.dto.GenereResponseDTO;

import java.util.List;
import java.util.ArrayList;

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
                    genere.getNome()
            ));
        }

        return generiDTO;
    }

}