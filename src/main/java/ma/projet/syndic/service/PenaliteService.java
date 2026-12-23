package ma.projet.syndic.service;

import ma.projet.syndic.model.Echéance;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PenaliteService {
    private final BigDecimal TAUX_PENALITE_MENSUEL = new BigDecimal("0.01"); // 1%
    private final BigDecimal MAX_PENALITE = new BigDecimal("0.10"); // 10% du montant initial
    private final int DELAI_PENALITE_JOURS = 30;

    public BigDecimal calculerPenalite(Echéance echéance, LocalDate dateCalcul) {
        LocalDate dateEchéance = echéance.getDateEcheance();
        long joursRetard = ChronoUnit.DAYS.between(dateEchéance, dateCalcul);

        if (joursRetard <= DELAI_PENALITE_JOURS) {
            return BigDecimal.ZERO;
        }

        int moisRetard = (int) ChronoUnit.MONTHS.between(dateEchéance, dateCalcul);
        BigDecimal penaliteTotal = BigDecimal.ZERO;
        BigDecimal montantRestant = echéance.getMontantInitial().subtract(echéance.getMontantPaye());

        for (int i = 0; i < moisRetard; i++) {
            BigDecimal penalite = montantRestant.multiply(TAUX_PENALITE_MENSUEL);
            // Plafonnement : ne pas dépasser 10% du montant initial
            BigDecimal maxMois = echéance.getMontantInitial().multiply(MAX_PENALITE);
            if (penaliteTotal.add(penalite).compareTo(maxMois) > 0) {
                penalite = maxMois.subtract(penaliteTotal);
            }
            penaliteTotal = penaliteTotal.add(penalite);
        }

        return penaliteTotal;
    }
}