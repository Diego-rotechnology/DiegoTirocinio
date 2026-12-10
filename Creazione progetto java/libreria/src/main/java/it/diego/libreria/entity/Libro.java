package it.diego.libreria.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.Set;
import java.util.HashSet;

// Rappresenta la tabella libro del database.
@Entity
@Table(name = "libro")
public class Libro {

    // L'ID viene generato automaticamente dal database.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titolo;

    // Può essere null se la data di pubblicazione non è conosciuta.
    @Column(name = "data_pubblicazione")
    private LocalDate dataPubblicazione;

    // Relazione molti-a-uno: più libri possono appartenere allo stesso genere.
    @ManyToOne
    @JoinColumn(name = "id_genere")
    private Genere genere;

    // Relazione molti-a-molti tra libri e autori.
    @ManyToMany
    @JoinTable(
            name = "libro_autori",
            joinColumns = @JoinColumn(name = "id_libro"),
            inverseJoinColumns = @JoinColumn(name = "id_autore")
    )
    private Set<Autore> autori = new HashSet<>();

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setDataPubblicazione(LocalDate dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }

    public LocalDate getDataPubblicazione() {
        return dataPubblicazione;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public Genere getGenere() {
        return genere;
    }

    public Integer getId() {
        return id;
    }

    // Consente di associare gli autori al libro.
    public void setAutori(Set<Autore> autori) {
        this.autori = autori;
    }

    // Restituisce gli autori associati al libro.
    public Set<Autore> getAutori() {
        return autori;
    }
}