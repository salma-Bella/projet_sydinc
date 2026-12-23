package ma.projet.syndic.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Paiement {
    private int id, lotId;
    private BigDecimal montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;

    public enum ModePaiement { ESPECES, CHEQUE, VIREMENT }

    public Paiement() {}

    public Paiement(int lotId, BigDecimal montant, LocalDate datePaiement, ModePaiement modePaiement) {
        this.lotId = lotId;
        this.montant = montant;
        this.datePaiement = datePaiement;
        this.modePaiement = modePaiement;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getLotId() { return lotId; }
    public BigDecimal getMontant() { return montant; }
    public LocalDate getDatePaiement() { return datePaiement; }
    public ModePaiement getModePaiement() { return modePaiement; }
    public void setModePaiement(ModePaiement m) { this.modePaiement = m; }
}