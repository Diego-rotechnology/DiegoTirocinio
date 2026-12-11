
package it.diego.libreria.dto;

import java.time.LocalDate;
import java.util.List;

// DTO utilizzato per trasferire al client i dati del libro.
public class LibroResponseDTO {

    // Contiene i dati del libro e degli autori associati.
    private Integer id;
    private String titolo;
    private LocalDate dataPubblicazione;
    private String genere;
    private List<AutoreResponseDTO> autori;

    // Costruttore.
    public LibroResponseDTO(
            Integer id,
            String titolo,
            LocalDate dataPubblicazione,
            String genere,
            List<AutoreResponseDTO> autori) {

        this.id = id;
        this.titolo = titolo;
        this.dataPubblicazione = dataPubblicazione;
        this.genere = genere;
        this.autori = autori;
    }

    public Integer getId() {
        return id;
    }

    public String getTitolo() {
        return titolo;
    }

    public LocalDate getDataPubblicazione() {
        return dataPubblicazione;
    }

    public String getGenere() {
        return genere;
    }

    public List<AutoreResponseDTO> getAutori() {
        return autori;
    }
}
