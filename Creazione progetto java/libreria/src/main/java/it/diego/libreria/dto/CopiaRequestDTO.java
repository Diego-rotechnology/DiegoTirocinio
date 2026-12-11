
package it.diego.libreria.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CopiaRequestDTO {

    @NotNull(message = "L'ID del libro è obbligatorio")
    @Positive(message = "L'ID del libro deve essere maggiore di zero")
    private Integer idLibro;

    @Size(max = 255, message = "La casa editrice non può superare 255 caratteri")
    private String casaEditrice;

    @NotNull(message = "Il numero di copie è obbligatorio")
    @Positive(message = "Il numero di copie deve essere maggiore di zero")
    private Integer numeroCopie;

    public CopiaRequestDTO() {
    }

    public Integer getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Integer idLibro) {
        this.idLibro = idLibro;
    }

    public String getCasaEditrice() {
        return casaEditrice;
    }

    public void setCasaEditrice(String casaEditrice) {
        this.casaEditrice = casaEditrice;
    }

    public Integer getNumeroCopie() {
        return numeroCopie;
    }

    public void setNumeroCopie(Integer numeroCopie) {
        this.numeroCopie = numeroCopie;
    }
}
