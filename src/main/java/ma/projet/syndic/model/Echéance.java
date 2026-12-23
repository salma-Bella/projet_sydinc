package ma.projet.syndic.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Echéance {
    private int id, lotId;
    private BigDecimal montantInitial;
    private BigDecimal montantPaye;
    private LocalDate dateEcheance;

    public Echéance(int id, int lotId, BigDecimal montantInitial, LocalDate dateEcheance) {
        this.id = id; this.lotId = lotId; this.montantInitial = montantInitial;
        this.montantPaye = BigDecimal.ZERO; this.dateEcheance = dateEcheance;
    }

    public boolean estEnRetard() {
        return dateEcheance.isBefore(LocalDate.now());
    }

    public LocalDate getDateEcheance() { return dateEcheance; }
    public BigDecimal getMontantInitial() { return montantInitial; }
    public BigDecimal getMontantRestant() { return montantInitial.subtract(montantPaye); }
    public BigDecimal getMontantPaye() { return montantPaye; }
    public void enregistrerPaiement(BigDecimal montant) {
        this.montantPaye = this.montantPaye.add(montant);
    }
}