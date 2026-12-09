package it.diego.libreria.controller;

import it.diego.libreria.service.GenereService;
import it.diego.libreria.dto.GenereResponseDTO;
import it.diego.libreria.dto.GenereRequestDTO;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Gestisce le richieste HTTP relative ai generi.
@RestController
// Definisce il percorso comune agli endpoint di questo Controller.
@RequestMapping("/generi")
public class GenereController {

    // Service necessario per gestire le operazioni sui generi.
    private final GenereService genereService;

    // Constructor injection: riceve il Service e inizializza il campo.
    public GenereController(GenereService genereService) {
        this.genereService = genereService;
    }

    // Gestisce la richiesta GET per recuperare tutti i generi.
    @GetMapping
    public ResponseEntity<List<GenereResponseDTO>> getAllGeneri() {
        return ResponseEntity.ok(genereService.getAllGeneri());
    }

    // Recupera un singolo genere tramite il suo ID.
    @GetMapping("/{id}")
    public ResponseEntity<GenereResponseDTO> getGenereById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(genereService.getGenereById(id));
    }

    // Gestisce la richiesta POST per creare un nuovo genere.
    @PostMapping
    public ResponseEntity<GenereResponseDTO> creaGenere(
            @RequestBody GenereRequestDTO dto) {

        return new ResponseEntity<>(
                genereService.creaGenere(dto),
                HttpStatus.CREATED
        );
    }

    // Gestisce la richiesta PUT per modificare un genere esistente.
    @PutMapping("/{id}")
    public ResponseEntity<GenereResponseDTO> aggiornaGenere(
            @PathVariable Integer id,
            @RequestBody GenereRequestDTO dto) {

        return ResponseEntity.ok(genereService.aggiornaGenere(id, dto));
    }

    // Gestisce la richiesta DELETE per eliminare un genere.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaGenere(@PathVariable Integer id) {

        genereService.eliminaGenere(id);

        return ResponseEntity.noContent().build();
    }
}