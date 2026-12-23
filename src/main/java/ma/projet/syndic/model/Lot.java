package ma.projet.syndic.model;

import java.math.BigDecimal;

public class Lot {
    private int id, numero, etage, residenceId, tantiemes;
    private BigDecimal surface;

    public Lot(int id) { this.id = id; }

    public Lot(int id, int numero, int etage, BigDecimal surface, int tantiemes, int residenceId) {
        this.id = id; this.numero = numero; this.etage = etage; this.surface = surface;
        this.tantiemes = tantiemes; this.residenceId = residenceId;
    }

    public int getId() { return id; }
    public int getNumero() { return numero; }
    public int getEtage() { return etage; }
    public BigDecimal getSurface() { return surface; }
    public int getTantiemes() { return tantiemes; }
    public int getResidenceId() { return residenceId; }
}