
package it.diego.libreria.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

// DTO utilizzato per ricevere i dati di un libro.
public class LibroRequestDTO {

    // Attributi che rappresentano i dati ricevuti dalla richiesta.
    @NotBlank(message = "Il titolo è obbligatorio")
    private String titolo;

    @NotNull(message = "La data di pubblicazione è obbligatoria")
    @PastOrPresent(message = "La data di pubblicazione non può essere futura")
    private LocalDate dataPubblicazione;

    private String genere;

    // Attiva la validazione dei campi interni di ogni autore.
    @Valid
    private List<AutoreRequestDTO> autori;

    // Costruttore senza parametri.
    public LibroRequestDTO() {
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getDataPubblicazione() {
        return dataPubblicazione;
    }

    public void setDataPubblicazione(LocalDate dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public List<AutoreRequestDTO> getAutori() {
        return autori;
    }

    public void setAutori(List<AutoreRequestDTO> autori) {
        this.autori = autori;
    }
}
