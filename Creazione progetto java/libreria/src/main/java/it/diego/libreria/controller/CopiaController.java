
package it.diego.libreria.controller;

import it.diego.libreria.service.CopiaService;
import it.diego.libreria.dto.CopiaRequestDTO;
import it.diego.libreria.dto.CopiaResponseDTO;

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

// Gestisce le richieste HTTP relative alle copie.
@RestController
@RequestMapping("/copie")
public class CopiaController {

    // Service necessario per gestire le operazioni sulle copie.
    private final CopiaService copiaService;

    // Constructor injection.
    public CopiaController(CopiaService copiaService) {
        this.copiaService = copiaService;
    }

    // Recupera tutte le copie.
    @GetMapping
    public ResponseEntity<List<CopiaResponseDTO>> getAllCopie() {
        return ResponseEntity.ok(copiaService.getAllCopie());
    }

    // Recupera una copia tramite il suo ID.
    @GetMapping("/{id}")
    public ResponseEntity<CopiaResponseDTO> getCopiaById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(copiaService.getCopiaById(id));
    }

    // Crea una nuova copia.
    @PostMapping
    public ResponseEntity<CopiaResponseDTO> creaCopia(
            @Valid @RequestBody CopiaRequestDTO dto) {

        return new ResponseEntity<>(
                copiaService.creaCopia(dto),
                HttpStatus.CREATED
        );
    }

    // Modifica una copia esistente.
    @PutMapping("/{id}")
    public ResponseEntity<CopiaResponseDTO> aggiornaCopia(
            @PathVariable Integer id,
            @Valid @RequestBody CopiaRequestDTO dto) {

        return ResponseEntity.ok(copiaService.aggiornaCopia(id, dto));
    }

    // Elimina una copia.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminaCopia(@PathVariable Integer id) {

        copiaService.eliminaCopia(id);

        return ResponseEntity.noContent().build();
    }
}
