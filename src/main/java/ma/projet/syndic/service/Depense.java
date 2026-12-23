package ma.projet.syndic.service;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Depense {
    private BigDecimal montant;
    private LocalDate date;
    private String categorie, fournisseur;
    private boolean prevenu;

    public Depense(BigDecimal montant, LocalDate date, String categorie, String fournisseur) {
        this.montant = montant; this.date = date; this.categorie = categorie; this.fournisseur = fournisseur;
    }

    public BigDecimal getMontant() { return montant; }
    public LocalDate getDate() { return date; }
    public String getCategorie() { return categorie; }
    public String getFournisseur() { return fournisseur; }
    public boolean isPrevenu() { return prevenu; }
    public void setPrevenu(boolean p) { this.prevenu = p; }
}