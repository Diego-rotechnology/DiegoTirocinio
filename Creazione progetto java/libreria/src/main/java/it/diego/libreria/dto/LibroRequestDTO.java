package it.diego.libreria.dto;

import java.time.LocalDate;

// DTO utilizzato per ricevere i dati di un libro.
public class LibroRequestDTO {

    // Attributi che rappresentano i dati ricevuti dalla richiesta.
    private String titolo;
    private LocalDate dataPubblicazione;
    private Integer idGenere;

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

    public Integer getIdGenere() {
        return idGenere;
    }

    public void setIdGenere(Integer idGenere) {
        this.idGenere = idGenere;
    }
}