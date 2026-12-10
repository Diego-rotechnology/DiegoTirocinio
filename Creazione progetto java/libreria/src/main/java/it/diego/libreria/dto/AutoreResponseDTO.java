package it.diego.libreria.dto;

import java.time.LocalDate;

public class AutoreResponseDTO {

    private Integer id;
    private String nome;
    private String cognome;
    private LocalDate dataDiNascita;
    private String nazionalita;

    public AutoreResponseDTO(
            Integer id,
            String nome,
            String cognome,
            LocalDate dataDiNascita,
            String nazionalita) {

        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiNascita = dataDiNascita;
        this.nazionalita = nazionalita;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public String getNazionalita() {
        return nazionalita;
    }
}