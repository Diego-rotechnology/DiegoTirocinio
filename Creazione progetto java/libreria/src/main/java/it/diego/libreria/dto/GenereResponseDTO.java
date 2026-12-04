package it.diego.libreria.dto;

// DTO utilizzato per restituire i dati di un genere.
public class GenereResponseDTO {

    private Integer id;
    private String nome;

    // Costruttore.
    public GenereResponseDTO(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Restituisce l'ID del genere.
    public Integer getId() {
        return id;
    }

    // Restituisce il nome del genere.
    public String getNome() {
        return nome;
    }
}