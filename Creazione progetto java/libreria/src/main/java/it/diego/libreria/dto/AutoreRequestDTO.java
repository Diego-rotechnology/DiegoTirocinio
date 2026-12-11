
package it.diego.libreria.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AutoreRequestDTO {

    private Integer id;

    @NotBlank(message = "Il nome dell'autore è obbligatorio")
    @Size(max = 45, message = "Il nome non può superare 45 caratteri")
    private String nome;

    @NotBlank(message = "Il cognome dell'autore è obbligatorio")
    @Size(max = 45, message = "Il cognome non può superare 45 caratteri")
    private String cognome;

    private LocalDate dataDiNascita;
    private String nazionalita;

    public AutoreRequestDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(LocalDate dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public String getNazionalita() {
        return nazionalita;
    }

    public void setNazionalita(String nazionalita) {
        this.nazionalita = nazionalita;
    }
}
