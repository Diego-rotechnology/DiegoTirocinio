
package it.diego.libreria.controller;

import it.diego.libreria.service.LibroService;
import it.diego.libreria.dto.LibroRequestDTO;
import it.diego.libreria.dto.LibroResponseDTO;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

// Gestisce le richieste HTTP relative ai libri.
@RestController
// Definisce il percorso comune agli endpoint di questo Controller.
@RequestMapping("/libri")
public class LibroController {

    // Service necessario per gestire le operazioni sui libri.
    private final LibroService libroService;

    // Constructor injection: riceve il Service e inizializza il campo.
    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Gestisce la richiesta GET per recuperare tutti i libri.
    @GetMapping
    public ResponseEntity<List<LibroResponseDTO>> getAllLibri() {
        return ResponseEntity.ok(libroService.getAllLibri());
    }

    // Recupera un singolo libro tramite il suo ID.
    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> getLibroById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(libroService.getLibroById(id));
    }

    // Gestisce la richiesta POST per inserire un nuovo libro.
    @PostMapping
    public ResponseEntity<LibroResponseDTO> creaLibro(
            @Valid @RequestBody LibroRequestDTO libroRequestDTO) {

        return new ResponseEntity<>(
                libroService.creaLibro(libroRequestDTO),
                HttpStatus.CREATED
        );
    }

    // Gestisce la richiesta PUT per modificare un libro.
    @PutMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> aggiornaLibro(
            @PathVariable Integer id,
            @Valid @RequestBody LibroRequestDTO libroRequestDTO) {

        return new ResponseEntity<>(
                libroService.aggiornaLibro(id, libroRequestDTO),
                HttpStatus.OK
        );
    }

    // Gestisce la richiesta DELETE per eliminare un libro.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaLibro(
            @PathVariable Integer id) {

        libroService.eliminaLibro(id);

        return ResponseEntity.noContent().build();
    }
}
