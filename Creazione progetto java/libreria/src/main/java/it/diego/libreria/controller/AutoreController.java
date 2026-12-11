
package it.diego.libreria.controller;

import it.diego.libreria.service.AutoreService;
import it.diego.libreria.dto.AutoreRequestDTO;
import it.diego.libreria.dto.AutoreResponseDTO;

import jakarta.validation.Valid;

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

// Gestisce le richieste HTTP relative agli autori.
@RestController
// Definisce il percorso comune agli endpoint di questo Controller.
@RequestMapping("/autori")
public class AutoreController {

    // Service necessario per gestire le operazioni sugli autori.
    private final AutoreService autoreService;

    // Constructor injection: riceve il Service e inizializza il campo.
    public AutoreController(AutoreService autoreService) {
        this.autoreService = autoreService;
    }

    // Gestisce la richiesta GET per recuperare tutti gli autori.
    @GetMapping
    public ResponseEntity<List<AutoreResponseDTO>> getAllAutori() {
        return ResponseEntity.ok(autoreService.getAllAutori());
    }

    // Recupera un singolo autore tramite il suo ID.
    @GetMapping("/{id}")
    public ResponseEntity<AutoreResponseDTO> getAutoreById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(autoreService.getAutoreById(id));
    }

    // Gestisce la richiesta POST per creare un nuovo autore.
    @PostMapping
    public ResponseEntity<AutoreResponseDTO> creaAutore(
            @Valid @RequestBody AutoreRequestDTO dto) {

        return new ResponseEntity<>(
                autoreService.creaAutore(dto),
                HttpStatus.CREATED
        );
    }

    // Gestisce la richiesta PUT per modificare un autore esistente.
    @PutMapping("/{id}")
    public ResponseEntity<AutoreResponseDTO> aggiornaAutore(
            @PathVariable Integer id,
            @Valid @RequestBody AutoreRequestDTO dto) {

        return ResponseEntity.ok(autoreService.aggiornaAutore(id, dto));
    }

    // Gestisce la richiesta DELETE per eliminare un autore.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaAutore(@PathVariable Integer id) {

        autoreService.eliminaAutore(id);

        return ResponseEntity.noContent().build();
    }
}
