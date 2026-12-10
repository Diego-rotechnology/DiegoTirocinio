package it.diego.libreria.dto;

import java.time.LocalDate;
import java.util.List;

// DTO utilizzato per ricevere i dati di un libro.
public class LibroRequestDTO {

    // Attributi che rappresentano i dati ricevuti dalla richiesta.
    private String titolo;
    private LocalDate dataPubblicazione;
    private String genere;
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