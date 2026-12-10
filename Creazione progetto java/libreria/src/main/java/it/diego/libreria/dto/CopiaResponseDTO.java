package it.diego.libreria.dto;

public class CopiaResponseDTO {

    private Integer id;
    private Integer idLibro;
    private String casaEditrice;
    private Integer numeroCopie;

    public CopiaResponseDTO(
            Integer id,
            Integer idLibro,
            String casaEditrice,
            Integer numeroCopie) {

        this.id = id;
        this.idLibro = idLibro;
        this.casaEditrice = casaEditrice;
        this.numeroCopie = numeroCopie;
    }

    public Integer getId() {
        return id;
    }

    public Integer getIdLibro() {
        return idLibro;
    }

    public String getCasaEditrice() {
        return casaEditrice;
    }

    public Integer getNumeroCopie() {
        return numeroCopie;
    }
}