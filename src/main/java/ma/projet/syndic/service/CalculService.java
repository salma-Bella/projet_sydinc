package ma.projet.syndic.service;

import ma.projet.syndic.model.Lot;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class CalculService {

    /**
     * Calcule la répartition des charges selon les tantièmes.
     * Retourne une map Lot -> Part calculée.
     * Applique la règle d'arrondi : l'écart est ajouté au lot avec le plus de tantièmes.
     */
    public Map<Lot, BigDecimal> repartirCharges(BigDecimal montantTotal, List<Lot> lots, int totalTantiemes) {
        Map<Lot, BigDecimal> resultats = new LinkedHashMap<>();
        BigDecimal sommeRepartie = BigDecimal.ZERO;

        // 1. Calcul de la part brute (arrondi au centime par lot)
        for (Lot lot : lots) {
            BigDecimal part = montantTotal
                .multiply(BigDecimal.valueOf(lot.getTantiemes()))
                .divide(BigDecimal.valueOf(totalTantiemes), 2, RoundingMode.HALF_UP);
            resultats.put(lot, part);
            sommeRepartie = sommeRepartie.add(part);
        }

        // 2. Gestion de l'écart d'arrondi
        BigDecimal ecart = montantTotal.subtract(sommeRepartie);
        if (ecart.compareTo(BigDecimal.ZERO) != 0) {
            Lot lotPrioritaire = lots.stream()
                .max(Comparator.comparingInt(Lot::getTantiemes))
                .orElse(lots.get(0));
            resultats.put(lotPrioritaire, resultats.get(lotPrioritaire).add(ecart));
        }

        return resultats;
    }
}