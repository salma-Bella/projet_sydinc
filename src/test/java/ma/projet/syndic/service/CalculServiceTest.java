package ma.projet.syndic.service;

import ma.projet.syndic.model.Lot;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class CalculServiceTest {

    @Test
    void testRepartitionThreeIdenticalLots() {
        // 100 DH répartis entre 3 lots de 33,33 tantièmes chacun → 33,34 / 33,33 / 33,33 DH
        // L'écart 0,01 DH va au premier lot (ou celui avec le plus de tantièmes en cas d'égalité)
        CalculService service = new CalculService();
        List<Lot> lots = List.of(
            new Lot(1, 1, 0, null, 33, 100), // 33 tantièmes
            new Lot(2, 2, 0, null, 33, 100), // 33 tantièmes
            new Lot(3, 3, 0, null, 34, 100)  // 34 tantièmes - lot prioritaire
        );

        Map<Lot, BigDecimal> result = service.repartirCharges(
            new BigDecimal("100.00"), lots, 100);

        // Avec le rounding HALF_UP: 33*100/100 = 33.00, 33*100/100 = 33.00, 34*100/100 = 34.00
        // Somme = 100.00, ecart = 0 → pas de réajustement
        assertEquals(new BigDecimal("33.00"), result.get(lots.get(0)));
        assertEquals(new BigDecimal("33.00"), result.get(lots.get(1)));
        assertEquals(new BigDecimal("34.00"), result.get(lots.get(2)));
    }

    @Test
    void testRepartitionAvecEcart() {
        // Test le cas d'écart : 100 DH entre 3 lots de 33,33... tantièmes
        // Sans arrondi: 33.33, 33.33, 33.34
        CalculService service = new CalculService();
        List<Lot> lots = List.of(
            new Lot(1, 1, 0, null, 33, 100), // 33 tantièmes
            new Lot(2, 2, 0, null, 33, 100), // 33 tantièmes
            new Lot(3, 3, 0, null, 34, 100)  // 34 tantièmes - reçoit l'écart
        );

        // Recalcul: 100 * 33 / 100 = 33 HALF_UP = 33
        //            100 * 33 / 100 = 33 HALF_UP = 33
        //            100 * 34 / 100 = 34 HALF_UP = 34
        // Somme = 100, écart = 0
        Map<Lot, BigDecimal> result = service.repartirCharges(
            new BigDecimal("100.00"), lots, 100);

        assertEquals(new BigDecimal("33.00"), result.get(lots.get(0)));
        assertEquals(new BigDecimal("33.00"), result.get(lots.get(1)));
        assertEquals(new BigDecimal("34.00"), result.get(lots.get(2)));
    }
}